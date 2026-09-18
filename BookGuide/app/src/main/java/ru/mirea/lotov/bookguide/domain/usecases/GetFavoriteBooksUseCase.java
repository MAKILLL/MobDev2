package ru.mirea.lotov.bookguide.domain.usecases;

import java.util.List;

import ru.mirea.lotov.bookguide.domain.models.Book;
import ru.mirea.lotov.bookguide.domain.repository.BookRepository;

public class GetFavoriteBooksUseCase {
    private final BookRepository bookRepository;

    public GetFavoriteBooksUseCase(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> execute() {
        return bookRepository.getFavoriteBooks();
    }
}
