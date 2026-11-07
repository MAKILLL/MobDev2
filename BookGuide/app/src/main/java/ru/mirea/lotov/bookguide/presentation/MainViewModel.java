package ru.mirea.lotov.bookguide.presentation;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ru.mirea.lotov.bookguide.domain.models.Book;
import ru.mirea.lotov.bookguide.domain.models.RecognitionResult;
import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.domain.repository.AuthRepository;
import ru.mirea.lotov.bookguide.domain.repository.BookClassifierRepository;
import ru.mirea.lotov.bookguide.domain.repository.BookRepository;
import ru.mirea.lotov.bookguide.domain.usecases.AddBookToFavoritesUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.GetBookDetailsUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.GetBooksUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.GetFavoriteBooksUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.GetUserProfileUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.LogoutUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.RecognizeBookCoverUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.RemoveBookFromFavoritesUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.SearchBooksUseCase;

public class MainViewModel extends ViewModel {
    private final GetBooksUseCase getBooksUseCase;
    private final SearchBooksUseCase searchBooksUseCase;
    private final GetBookDetailsUseCase getBookDetailsUseCase;
    private final AddBookToFavoritesUseCase addBookToFavoritesUseCase;
    private final RemoveBookFromFavoritesUseCase removeBookFromFavoritesUseCase;
    private final GetFavoriteBooksUseCase getFavoriteBooksUseCase;
    private final GetUserProfileUseCase getUserProfileUseCase;
    private final LogoutUseCase logoutUseCase;
    private final RecognizeBookCoverUseCase recognizeBookCoverUseCase;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final MutableLiveData<UserProfile> userProfile = new MutableLiveData<>();
    private final MutableLiveData<List<Book>> networkBooks = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<List<Book>> roomFavoriteBooks = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Book> selectedBook = new MutableLiveData<>();
    private final MutableLiveData<RecognitionResult> recognitionResult = new MutableLiveData<>();
    private final MutableLiveData<String> statusMessage = new MutableLiveData<>("Загрузка каталога...");

    // MediatorLiveData объединяет данные из сети (Retrofit) и локальной БД (Room)
    private final MediatorLiveData<String> combinedFeed = new MediatorLiveData<>();

    public MainViewModel(AuthRepository authRepository,
                         BookRepository bookRepository,
                         BookClassifierRepository classifierRepository) {
        this.getBooksUseCase = new GetBooksUseCase(bookRepository);
        this.searchBooksUseCase = new SearchBooksUseCase(bookRepository);
        this.getBookDetailsUseCase = new GetBookDetailsUseCase(bookRepository);
        this.addBookToFavoritesUseCase = new AddBookToFavoritesUseCase(bookRepository);
        this.removeBookFromFavoritesUseCase = new RemoveBookFromFavoritesUseCase(bookRepository);
        this.getFavoriteBooksUseCase = new GetFavoriteBooksUseCase(bookRepository);
        this.getUserProfileUseCase = new GetUserProfileUseCase(authRepository);
        this.logoutUseCase = new LogoutUseCase(authRepository);
        this.recognizeBookCoverUseCase = new RecognizeBookCoverUseCase(classifierRepository);

        combinedFeed.addSource(networkBooks, books -> mergeSources());
        combinedFeed.addSource(roomFavoriteBooks, favs -> mergeSources());

        userProfile.setValue(getUserProfileUseCase.execute());
        refreshFavorites();
        loadData();
    }

    public LiveData<UserProfile> getUserProfile() { return userProfile; }
    public LiveData<List<Book>> getNetworkBooks() { return networkBooks; }
    public LiveData<List<Book>> getFavoriteBooks() { return roomFavoriteBooks; }
    public LiveData<Book> getSelectedBook() { return selectedBook; }
    public LiveData<RecognitionResult> getRecognitionResult() { return recognitionResult; }
    public LiveData<String> getCombinedFeed() { return combinedFeed; }
    public LiveData<String> getStatusMessage() { return statusMessage; }

    public void loadData() {
        statusMessage.setValue("Загрузка каталога с dBooks API...");
        executor.execute(() -> {
            List<Book> remote = getBooksUseCase.execute();
            networkBooks.postValue(remote);
            statusMessage.postValue("Загружено книг: " + remote.size());
        });
    }

    public void searchBooks(String query) {
        statusMessage.setValue("Поиск: " + query + "...");
        executor.execute(() -> {
            List<Book> result = searchBooksUseCase.execute(query);
            networkBooks.postValue(result);
            statusMessage.postValue("Найдено книг: " + result.size());
        });
    }

    public void selectBook(Book book) {
        selectedBook.setValue(book);
        executor.execute(() -> {
            Book detailed = getBookDetailsUseCase.execute(book.getId());
            if (detailed != null) {
                selectedBook.postValue(detailed);
            }
        });
    }

    public boolean isFavorite(String bookId) {
        List<Book> favs = roomFavoriteBooks.getValue();
        if (favs == null || bookId == null) return false;
        for (Book b : favs) {
            if (bookId.equals(b.getId())) return true;
        }
        return false;
    }

    public void toggleFavorite(Book book) {
        if (isFavorite(book.getId())) {
            removeBookFromFavoritesUseCase.execute(book.getId());
        } else {
            addBookToFavoritesUseCase.execute(book);
        }
        refreshFavorites();
    }

    public void refreshFavorites() {
        roomFavoriteBooks.setValue(getFavoriteBooksUseCase.execute());
    }

    public void recognizeSampleCover() {
        RecognitionResult result = recognizeBookCoverUseCase.execute("sample_cover.jpg");
        recognitionResult.setValue(result);
    }

    public void logout() {
        logoutUseCase.execute();
        userProfile.setValue(getUserProfileUseCase.execute());
    }

    private void mergeSources() {
        List<Book> remote = networkBooks.getValue();
        List<Book> favs = roomFavoriteBooks.getValue();
        int remoteCount = remote == null ? 0 : remote.size();
        int favCount = favs == null ? 0 : favs.size();
        combinedFeed.setValue("Каталог (Retrofit): " + remoteCount + " | Избранное (Room): " + favCount);
    }

    @Override
    protected void onCleared() {
        executor.shutdown();
        super.onCleared();
    }
}
