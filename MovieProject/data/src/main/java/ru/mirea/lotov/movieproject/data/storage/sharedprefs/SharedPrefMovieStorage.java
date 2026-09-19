package ru.mirea.lotov.movieproject.data.storage.sharedprefs;

import android.content.Context;
import android.content.SharedPreferences;

import java.time.LocalDate;

import ru.mirea.lotov.movieproject.data.storage.MovieStorage;
import ru.mirea.lotov.movieproject.data.storage.models.Movie;

public class SharedPrefMovieStorage implements MovieStorage {
    private static final String SHARED_PREFS_NAME = "movie_prefs";
    private static final String KEY_NAME = "movie_name";
    private static final String KEY_DATE = "movie_date";
    private static final String KEY_ID = "movie_id";

    private final SharedPreferences sharedPreferences;

    public SharedPrefMovieStorage(Context context) {
        this.sharedPreferences = context.getSharedPreferences(SHARED_PREFS_NAME, Context.MODE_PRIVATE);
    }

    @Override
    public Movie get() {
        String movieName = sharedPreferences.getString(KEY_NAME, "Нет сохраненного фильма");
        String movieDate = sharedPreferences.getString(KEY_DATE, LocalDate.now().toString());
        int movieId = sharedPreferences.getInt(KEY_ID, -1);
        return new Movie(movieId, movieName, movieDate);
    }

    @Override
    public boolean save(Movie movie) {
        return sharedPreferences.edit()
                .putString(KEY_NAME, movie.getName())
                .putString(KEY_DATE, movie.getLocalDate())
                .putInt(KEY_ID, movie.getId())
                .commit();
    }
}
