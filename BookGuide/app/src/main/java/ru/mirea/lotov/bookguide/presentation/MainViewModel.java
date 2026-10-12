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
import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.domain.repository.AuthRepository;
import ru.mirea.lotov.bookguide.domain.repository.BookRepository;
import ru.mirea.lotov.bookguide.domain.usecases.AddBookToFavoritesUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.GetBooksUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.GetFavoriteBooksUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.GetUserProfileUseCase;

public class MainViewModel extends ViewModel {
    private final GetBooksUseCase getBooksUseCase;
    private final GetFavoriteBooksUseCase getFavoriteBooksUseCase;
    private final AddBookToFavoritesUseCase addBookToFavoritesUseCase;
    private final GetUserProfileUseCase getUserProfileUseCase;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final MutableLiveData<UserProfile> userProfile = new MutableLiveData<>();
    private final MutableLiveData<List<Book>> networkBooks = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<List<Book>> roomFavoriteBooks = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<String> statusMessage = new MutableLiveData<>("Загрузка книг...");

    // MediatorLiveData объединяет данные из сети (Retrofit) и локальной БД (Room)
    private final MediatorLiveData<String> combinedFeed = new MediatorLiveData<>();

    public MainViewModel(AuthRepository authRepository, BookRepository bookRepository) {
        this.getBooksUseCase = new GetBooksUseCase(bookRepository);
        this.getFavoriteBooksUseCase = new GetFavoriteBooksUseCase(bookRepository);
        this.addBookToFavoritesUseCase = new AddBookToFavoritesUseCase(bookRepository);
        this.getUserProfileUseCase = new GetUserProfileUseCase(authRepository);

        combinedFeed.addSource(networkBooks, books -> mergeSources());
        combinedFeed.addSource(roomFavoriteBooks, favs -> mergeSources());

        userProfile.setValue(getUserProfileUseCase.execute());
    }

    public LiveData<UserProfile> getUserProfile() { return userProfile; }
    public LiveData<List<Book>> getNetworkBooks() { return networkBooks; }
    public LiveData<String> getCombinedFeed() { return combinedFeed; }
    public LiveData<String> getStatusMessage() { return statusMessage; }

    public void loadData() {
        statusMessage.setValue("Загрузка каталога с dBooks API...");
        // Сетевые запросы выполняем в фоновом потоке, чтобы не блокировать UI
        executor.execute(() -> {
            try {
                List<Book> remote = getBooksUseCase.execute();
                networkBooks.postValue(remote);
                roomFavoriteBooks.postValue(getFavoriteBooksUseCase.execute());
                statusMessage.postValue("Загружено книг: " + remote.size());
            } catch (Exception e) {
                statusMessage.postValue("Ошибка загрузки: " + e.getMessage());
            }
        });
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
