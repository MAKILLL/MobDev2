package ru.mirea.lotov.bookguide.domain.repository;

import java.util.List;

import ru.mirea.lotov.bookguide.domain.models.Book;

public interface BookRepository {
    List<Book> getBooks();
    List<Book> searchBooks(String query);
    Book getBookDetails(String id);
    boolean addToFavorites(Book book);
    boolean removeFromFavorites(String bookId);
    List<Book> getFavoriteBooks();
}
