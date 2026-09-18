package ru.mirea.lotov.bookguide.presentation;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.data.repository.BookRepositoryImpl;
import ru.mirea.lotov.bookguide.domain.models.Book;
import ru.mirea.lotov.bookguide.domain.repository.BookRepository;
import ru.mirea.lotov.bookguide.domain.usecases.GetBooksUseCase;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textViewBooks = findViewById(R.id.textViewBooks);
        BookRepository bookRepository = new BookRepositoryImpl();
        GetBooksUseCase getBooksUseCase = new GetBooksUseCase(bookRepository);

        findViewById(R.id.buttonLoadBooks).setOnClickListener(v -> {
            List<Book> books = getBooksUseCase.execute();
            StringBuilder sb = new StringBuilder();
            for (Book book : books) {
                sb.append("• ").append(book.getTitle())
                        .append(" — ").append(book.getAuthors())
                        .append("\n");
            }
            textViewBooks.setText(sb.toString());
        });
    }
}
