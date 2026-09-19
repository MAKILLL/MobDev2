package ru.mirea.lotov.movieproject.presentation;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import ru.mirea.lotov.movieproject.R;
import ru.mirea.lotov.movieproject.data.repository.MovieRepositoryImpl;
import ru.mirea.lotov.movieproject.data.storage.MovieStorage;
import ru.mirea.lotov.movieproject.data.storage.sharedprefs.SharedPrefMovieStorage;
import ru.mirea.lotov.movieproject.domain.models.Movie;
import ru.mirea.lotov.movieproject.domain.repository.MovieRepository;
import ru.mirea.lotov.movieproject.domain.usecases.GetFavoriteFilmUseCase;
import ru.mirea.lotov.movieproject.domain.usecases.SaveMovieToFavoriteUseCase;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editTextMovie = findViewById(R.id.editTextMovie);
        TextView textViewMovie = findViewById(R.id.textViewMovie);

        MovieStorage movieStorage = new SharedPrefMovieStorage(getApplicationContext());
        MovieRepository movieRepository = new MovieRepositoryImpl(movieStorage);

        findViewById(R.id.buttonSaveMovie).setOnClickListener(view -> {
            String title = editTextMovie.getText().toString();
            boolean result = new SaveMovieToFavoriteUseCase(movieRepository).execute(new Movie(2, title));
            textViewMovie.setText(String.format("Результат сохранения: %s", result));
        });

        findViewById(R.id.buttonGetMovie).setOnClickListener(view -> {
            Movie movie = new GetFavoriteFilmUseCase(movieRepository).execute();
            textViewMovie.setText(String.format("Любимый фильм: %s", movie.getName()));
        });
    }
}
