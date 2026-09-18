package ru.mirea.lotov.movieproject.data.repository;

import android.content.Context;
import android.content.SharedPreferences;

import ru.mirea.lotov.movieproject.domain.models.Movie;
import ru.mirea.lotov.movieproject.domain.repository.MovieRepository;

public class MovieRepositoryImpl implements MovieRepository {
    private static final String SHARED_PREFS_NAME = "movie_prefs";
    private static final String KEY_MOVIE_NAME = "movie_name";

    private final SharedPreferences sharedPreferences;

    // Context передается только сюда (в data), слой domain о нем ничего не знает
    public MovieRepositoryImpl(Context context) {
        this.sharedPreferences = context.getSharedPreferences(SHARED_PREFS_NAME, Context.MODE_PRIVATE);
    }

    @Override
    public boolean saveMovie(Movie movie) {
        return sharedPreferences.edit()
                .putString(KEY_MOVIE_NAME, movie.getName())
                .commit();
    }

    @Override
    public Movie getMovie() {
        String movieName = sharedPreferences.getString(KEY_MOVIE_NAME, "Нет сохраненного фильма");
        return new Movie(1, movieName);
    }
}
