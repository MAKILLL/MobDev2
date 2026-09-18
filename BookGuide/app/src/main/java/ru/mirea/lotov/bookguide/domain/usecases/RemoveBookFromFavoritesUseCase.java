package ru.mirea.lotov.bookguide.domain.usecases;

import ru.mirea.lotov.bookguide.domain.repository.BookRepository;

public class RemoveBookFromFavoritesUseCase {
    private final BookRepository bookRepository;

    public RemoveBookFromFavoritesUseCase(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public boolean execute(String bookId) {
        return bookRepository.removeFromFavorites(bookId);
    }
}
