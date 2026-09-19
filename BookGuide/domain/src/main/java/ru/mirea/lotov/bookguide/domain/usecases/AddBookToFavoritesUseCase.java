package ru.mirea.lotov.bookguide.domain.usecases;

import ru.mirea.lotov.bookguide.domain.models.Book;
import ru.mirea.lotov.bookguide.domain.repository.BookRepository;

public class AddBookToFavoritesUseCase {
    private final BookRepository bookRepository;

    public AddBookToFavoritesUseCase(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public boolean execute(Book book) {
        return bookRepository.addToFavorites(book);
    }
}
