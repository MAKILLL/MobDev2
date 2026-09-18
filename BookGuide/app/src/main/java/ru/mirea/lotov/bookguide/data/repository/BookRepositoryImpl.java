package ru.mirea.lotov.bookguide.data.repository;

import java.util.ArrayList;
import java.util.List;

import ru.mirea.lotov.bookguide.domain.models.Book;
import ru.mirea.lotov.bookguide.domain.repository.BookRepository;

// Тестовые данные-заглушки на первом этапе (ПР1)
public class BookRepositoryImpl implements BookRepository {
    private final List<Book> mockBooks = new ArrayList<>();
    private final List<Book> favorites = new ArrayList<>();

    public BookRepositoryImpl() {
        mockBooks.add(new Book("1", "Clean Architecture", "A Craftsman's Guide", "Robert C. Martin", ""));
        mockBooks.add(new Book("2", "Effective Java", "Best Practices for the Java Platform", "Joshua Bloch", ""));
        mockBooks.add(new Book("3", "Android Programming", "The Big Nerd Ranch Guide", "Bill Phillips", ""));
    }

    @Override
    public List<Book> getBooks() {
        return new ArrayList<>(mockBooks);
    }

    @Override
    public List<Book> searchBooks(String query) {
        List<Book> result = new ArrayList<>();
        for (Book b : mockBooks) {
            if (b.getTitle().toLowerCase().contains(query.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    @Override
    public Book getBookDetails(String id) {
        for (Book b : mockBooks) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return mockBooks.get(0);
    }

    @Override
    public boolean addToFavorites(Book book) {
        favorites.add(book);
        return true;
    }

    @Override
    public boolean removeFromFavorites(String bookId) {
        return favorites.removeIf(b -> b.getId().equals(bookId));
    }

    @Override
    public List<Book> getFavoriteBooks() {
        return new ArrayList<>(favorites);
    }
}
