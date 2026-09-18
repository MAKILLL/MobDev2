package ru.mirea.lotov.bookguide.domain.usecases;

import java.util.List;

import ru.mirea.lotov.bookguide.domain.models.Book;
import ru.mirea.lotov.bookguide.domain.repository.BookRepository;

public class SearchBooksUseCase {
    private final BookRepository bookRepository;

    public SearchBooksUseCase(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> execute(String query) {
        return bookRepository.searchBooks(query);
    }
}
