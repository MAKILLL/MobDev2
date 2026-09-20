package ru.mirea.lotov.movieproject.presentation;

import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.lotov.movieproject.R;
import ru.mirea.lotov.movieproject.domain.models.Movie;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private MainViewModel mainViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "MainActivity created");

        EditText editTextMovie = findViewById(R.id.editTextMovie);
        TextView textViewMovie = findViewById(R.id.textViewMovie);

        // При повороте экрана ViewModelProvider вернет тот же экземпляр MainViewModel
        mainViewModel = new ViewModelProvider(this, new ViewModelFactory(this))
                .get(MainViewModel.class);

        mainViewModel.getFavoriteMovie().observe(this, textViewMovie::setText);

        findViewById(R.id.buttonSaveMovie).setOnClickListener(view ->
                mainViewModel.setText(new Movie(2, editTextMovie.getText().toString())));

        findViewById(R.id.buttonGetMovie).setOnClickListener(view ->
                mainViewModel.getText());
    }
}
