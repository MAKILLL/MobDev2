package ru.mirea.lotov.movieproject.presentation;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.lotov.movieproject.data.repository.MovieRepositoryImpl;
import ru.mirea.lotov.movieproject.data.storage.MovieStorage;
import ru.mirea.lotov.movieproject.data.storage.sharedprefs.SharedPrefMovieStorage;
import ru.mirea.lotov.movieproject.domain.repository.MovieRepository;

// Фабрика нужна, чтобы передать репозиторий в MainViewModel, не завязывая саму ViewModel на Context
public class ViewModelFactory implements ViewModelProvider.Factory {
    private final Context appContext;

    public ViewModelFactory(Context context) {
        this.appContext = context.getApplicationContext();
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        MovieStorage sharedPrefMovieStorage = new SharedPrefMovieStorage(appContext);
        MovieRepository movieRepository = new MovieRepositoryImpl(sharedPrefMovieStorage);
        return (T) new MainViewModel(movieRepository);
    }
}
