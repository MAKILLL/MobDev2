package ru.mirea.lotov.bookguide.presentation;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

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

    private final MutableLiveData<UserProfile> userProfile = new MutableLiveData<>();
    private final MutableLiveData<List<Book>> networkBooks = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<List<Book>> roomFavoriteBooks = new MutableLiveData<>(new ArrayList<>());

    // MediatorLiveData объединяет данные из двух источников: сети (NetworkApi) и локальной БД (Room)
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

    public LiveData<UserProfile> getUserProfile() {
        return userProfile;
    }

    public LiveData<List<Book>> getNetworkBooks() {
        return networkBooks;
    }

    public LiveData<String> getCombinedFeed() {
        return combinedFeed;
    }

    public void loadData() {
        List<Book> remote = getBooksUseCase.execute();
        networkBooks.setValue(remote);

        UserProfile current = userProfile.getValue();
        if (current != null && !current.isGuest() && !remote.isEmpty()) {
            addBookToFavoritesUseCase.execute(remote.get(0));
        }
        roomFavoriteBooks.setValue(getFavoriteBooksUseCase.execute());
    }

    private void mergeSources() {
        List<Book> remote = networkBooks.getValue();
        List<Book> favs = roomFavoriteBooks.getValue();

        StringBuilder sb = new StringBuilder();
        sb.append("Сетевой источник (NetworkApi):\n");
        if (remote != null) {
            for (Book b : remote) {
                sb.append("• ").append(b.getTitle()).append(" — ").append(b.getAuthors()).append("\n");
            }
        }
        sb.append("\nЛокальная БД (Room, избранное): ")
                .append(favs == null ? 0 : favs.size()).append("\n");
        if (favs != null) {
            for (Book b : favs) {
                sb.append("★ ").append(b.getTitle()).append("\n");
            }
        }
        combinedFeed.setValue(sb.toString());
    }
}
