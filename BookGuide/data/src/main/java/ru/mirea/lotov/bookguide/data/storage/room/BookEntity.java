package ru.mirea.lotov.bookguide.data.storage.room;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorite_books")
public class BookEntity {
    @PrimaryKey
    @NonNull
    public String id;
    public String title;
    public String subtitle;
    public String authors;
    public String imageUrl;
    public String description;
    public String year;
    public String pages;
    public String publisher;

    public BookEntity(@NonNull String id, String title, String subtitle, String authors,
                      String imageUrl, String description, String year, String pages, String publisher) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.authors = authors;
        this.imageUrl = imageUrl;
        this.description = description;
        this.year = year;
        this.pages = pages;
        this.publisher = publisher;
    }
}
