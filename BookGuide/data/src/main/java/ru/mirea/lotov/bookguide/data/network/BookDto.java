package ru.mirea.lotov.bookguide.data.network;

public class BookDto {
    public String id;
    public String title;
    public String subtitle;
    public String authors;
    public String image;
    public String description;
    public String year;
    public String pages;
    public String publisher;

    public BookDto(String id, String title, String subtitle, String authors, String image,
                   String description, String year, String pages, String publisher) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.authors = authors;
        this.image = image;
        this.description = description;
        this.year = year;
        this.pages = pages;
        this.publisher = publisher;
    }
}
