package ru.mirea.lotov.bookguide.data.repository;

import android.content.Context;

import java.util.List;

import ru.mirea.lotov.bookguide.data.mapper.BookMapper;
import ru.mirea.lotov.bookguide.data.network.NetworkApi;
import ru.mirea.lotov.bookguide.data.storage.room.BookDao;
import ru.mirea.lotov.bookguide.data.storage.room.BookDatabase;
import ru.mirea.lotov.bookguide.data.storage.room.BookEntity;
import ru.mirea.lotov.bookguide.domain.models.Book;
import ru.mirea.lotov.bookguide.domain.repository.BookRepository;

// Репозиторий связывает два источника данных: сетевой NetworkApi и локальную БД Room
public class BookRepositoryImpl implements BookRepository {
    private final NetworkApi networkApi;
    private final BookDao bookDao;

    public BookRepositoryImpl(Context context) {
        this(new NetworkApi(), BookDatabase.getInstance(context).bookDao());
    }

    public BookRepositoryImpl(NetworkApi networkApi, BookDao bookDao) {
        this.networkApi = networkApi;
        this.bookDao = bookDao;
    }

    @Override
    public List<Book> getBooks() {
        return BookMapper.fromDtoList(networkApi.fetchBooks());
    }

    @Override
    public List<Book> searchBooks(String query) {
        return BookMapper.fromDtoList(networkApi.searchBooks(query));
    }

    @Override
    public Book getBookDetails(String id) {
        BookEntity local = bookDao.findById(id);
        if (local != null) {
            return BookMapper.fromEntity(local);
        }
        return BookMapper.fromDto(networkApi.fetchBookById(id));
    }

    @Override
    public boolean addToFavorites(Book book) {
        bookDao.insertFavorite(BookMapper.toEntity(book));
        return true;
    }

    @Override
    public boolean removeFromFavorites(String bookId) {
        return bookDao.deleteById(bookId) > 0;
    }

    @Override
    public List<Book> getFavoriteBooks() {
        return BookMapper.fromEntityList(bookDao.getAllFavorites());
    }
}
