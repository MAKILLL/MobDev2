package ru.mirea.lotov.bookguide.presentation;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.lotov.bookguide.data.repository.AuthRepositoryImpl;
import ru.mirea.lotov.bookguide.data.repository.BookClassifierRepositoryImpl;
import ru.mirea.lotov.bookguide.data.repository.BookRepositoryImpl;
import ru.mirea.lotov.bookguide.data.storage.sharedprefs.SharedPrefUserStorage;
import ru.mirea.lotov.bookguide.domain.repository.AuthRepository;
import ru.mirea.lotov.bookguide.domain.repository.BookClassifierRepository;
import ru.mirea.lotov.bookguide.domain.repository.BookRepository;

public class BookViewModelFactory implements ViewModelProvider.Factory {
    private final Context appContext;

    public BookViewModelFactory(Context context) {
        this.appContext = context.getApplicationContext();
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        AuthRepository authRepository = new AuthRepositoryImpl(
                appContext,
                new SharedPrefUserStorage(appContext)
        );
        if (modelClass.isAssignableFrom(AuthViewModel.class)) {
            return (T) new AuthViewModel(authRepository);
        }
        BookRepository bookRepository = new BookRepositoryImpl(appContext);
        BookClassifierRepository classifierRepository = new BookClassifierRepositoryImpl();
        if (modelClass.isAssignableFrom(MainViewModel.class)) {
            return (T) new MainViewModel(authRepository, bookRepository, classifierRepository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
    }
}
