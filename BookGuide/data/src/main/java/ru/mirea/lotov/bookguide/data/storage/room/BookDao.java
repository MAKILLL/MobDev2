package ru.mirea.lotov.bookguide.data.storage.room;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface BookDao {
    @Query("SELECT * FROM favorite_books")
    List<BookEntity> getAllFavorites();

    @Query("SELECT * FROM favorite_books WHERE id = :bookId LIMIT 1")
    BookEntity findById(String bookId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertFavorite(BookEntity book);

    @Query("DELETE FROM favorite_books WHERE id = :bookId")
    int deleteById(String bookId);
}
