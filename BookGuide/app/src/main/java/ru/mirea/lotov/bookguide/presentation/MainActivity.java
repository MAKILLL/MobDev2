package ru.mirea.lotov.bookguide.presentation;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.presentation.adapter.BookAdapter;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textViewTitle = findViewById(R.id.textViewTitle);
        TextView textViewSummary = findViewById(R.id.textViewSummary);
        RecyclerView recyclerView = findViewById(R.id.recyclerViewBooks);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        BookAdapter adapter = new BookAdapter(book ->
                Toast.makeText(this, "Выбрана книга: " + book.getTitle(), Toast.LENGTH_SHORT).show());
        recyclerView.setAdapter(adapter);

        MainViewModel viewModel = new ViewModelProvider(this, new BookViewModelFactory(this))
                .get(MainViewModel.class);

        viewModel.getUserProfile().observe(this, user ->
                textViewTitle.setText("Каталог книг (" + user.getEmail() + ")"));

        viewModel.getNetworkBooks().observe(this, adapter::setBooks);

        viewModel.getCombinedFeed().observe(this, summary ->
                textViewSummary.setText("Данные обновлены через MediatorLiveData (сеть + Room)"));

        viewModel.loadData();
    }
}
