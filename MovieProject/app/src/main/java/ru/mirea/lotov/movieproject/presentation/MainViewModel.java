package ru.mirea.lotov.movieproject.presentation;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import ru.mirea.lotov.movieproject.domain.models.Movie;
import ru.mirea.lotov.movieproject.domain.repository.MovieRepository;
import ru.mirea.lotov.movieproject.domain.usecases.GetFavoriteFilmUseCase;
import ru.mirea.lotov.movieproject.domain.usecases.SaveMovieToFavoriteUseCase;

public class MainViewModel extends ViewModel {
    private static final String TAG = "MainViewModel";

    private final MovieRepository movieRepository;
    private final MutableLiveData<String> favoriteMovie = new MutableLiveData<>();

    public MainViewModel(MovieRepository movieRepository) {
        Log.d(TAG, "MainViewModel created");
        this.movieRepository = movieRepository;
    }

    public LiveData<String> getFavoriteMovie() {
        return favoriteMovie;
    }

    public void setText(Movie movie) {
        boolean result = new SaveMovieToFavoriteUseCase(movieRepository).execute(movie);
        favoriteMovie.setValue(result ? "Фильм сохранен: " + movie.getName() : "Введите название фильма");
    }

    public void getText() {
        Movie movie = new GetFavoriteFilmUseCase(movieRepository).execute();
        favoriteMovie.setValue(String.format("Любимый фильм: %s", movie.getName()));
    }

    @Override
    protected void onCleared() {
        // Вызывается только при окончательном закрытии Activity, но не при повороте экрана
        Log.d(TAG, "MainViewModel cleared");
        super.onCleared();
    }
}
