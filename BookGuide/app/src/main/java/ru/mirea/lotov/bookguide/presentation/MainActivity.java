package ru.mirea.lotov.bookguide.presentation;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.lotov.bookguide.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textViewTitle = findViewById(R.id.textViewTitle);
        TextView textViewBooks = findViewById(R.id.textViewBooks);

        MainViewModel viewModel = new ViewModelProvider(this, new BookViewModelFactory(this))
                .get(MainViewModel.class);

        viewModel.getUserProfile().observe(this, user ->
                textViewTitle.setText("Пользователь: " + user.getEmail() + (user.isGuest() ? " (Гость)" : "")));

        viewModel.getCombinedFeed().observe(this, textViewBooks::setText);

        findViewById(R.id.buttonLoadBooks).setOnClickListener(v -> viewModel.loadData());
    }
}
