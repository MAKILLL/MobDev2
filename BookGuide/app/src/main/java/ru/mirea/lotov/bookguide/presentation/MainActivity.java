package ru.mirea.lotov.bookguide.presentation;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.data.repository.AuthRepositoryImpl;
import ru.mirea.lotov.bookguide.data.repository.BookRepositoryImpl;
import ru.mirea.lotov.bookguide.data.storage.sharedprefs.SharedPrefUserStorage;
import ru.mirea.lotov.bookguide.domain.models.Book;
import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.domain.repository.AuthRepository;
import ru.mirea.lotov.bookguide.domain.repository.BookRepository;
import ru.mirea.lotov.bookguide.domain.usecases.AddBookToFavoritesUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.GetBooksUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.GetFavoriteBooksUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.GetUserProfileUseCase;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textViewTitle = findViewById(R.id.textViewTitle);
        TextView textViewBooks = findViewById(R.id.textViewBooks);

        AuthRepository authRepository = new AuthRepositoryImpl(
                getApplicationContext(),
                new SharedPrefUserStorage(getApplicationContext())
        );
        BookRepository bookRepository = new BookRepositoryImpl(getApplicationContext());

        UserProfile user = new GetUserProfileUseCase(authRepository).execute();
        textViewTitle.setText("Пользователь: " + user.getEmail() + (user.isGuest() ? " (Гость)" : ""));

        GetBooksUseCase getBooksUseCase = new GetBooksUseCase(bookRepository);
        AddBookToFavoritesUseCase addFavUseCase = new AddBookToFavoritesUseCase(bookRepository);
        GetFavoriteBooksUseCase getFavUseCase = new GetFavoriteBooksUseCase(bookRepository);

        findViewById(R.id.buttonLoadBooks).setOnClickListener(v -> {
            List<Book> books = getBooksUseCase.execute();
            if (!user.isGuest() && !books.isEmpty()) {
                addFavUseCase.execute(books.get(0));
            }
            List<Book> favs = getFavUseCase.execute();

            StringBuilder sb = new StringBuilder();
            sb.append("Книги из NetworkApi (mock):\n");
            for (Book book : books) {
                sb.append("• ").append(book.getTitle()).append(" — ").append(book.getAuthors()).append("\n");
            }
            sb.append("\nВ избранном (Room): ").append(favs.size());
            textViewBooks.setText(sb.toString());
        });
    }
}
