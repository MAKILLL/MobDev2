package ru.mirea.lotov.bookguide.domain.usecases;

import ru.mirea.lotov.bookguide.domain.models.Book;
import ru.mirea.lotov.bookguide.domain.repository.BookRepository;

public class GetBookDetailsUseCase {
    private final BookRepository bookRepository;

    public GetBookDetailsUseCase(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book execute(String bookId) {
        return bookRepository.getBookDetails(bookId);
    }
}
