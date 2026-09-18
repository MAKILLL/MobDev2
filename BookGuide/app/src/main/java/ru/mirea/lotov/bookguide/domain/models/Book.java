package ru.mirea.lotov.bookguide.domain.models;

public class Book {
    private final String id;
    private final String title;
    private final String subtitle;
    private final String authors;
    private final String imageUrl;
    private final String description;
    private final String year;
    private final String pages;
    private final String publisher;

    public Book(String id, String title, String subtitle, String authors, String imageUrl) {
        this(id, title, subtitle, authors, imageUrl, "", "", "", "");
    }

    public Book(String id, String title, String subtitle, String authors, String imageUrl,
                String description, String year, String pages, String publisher) {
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

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getSubtitle() { return subtitle; }
    public String getAuthors() { return authors; }
    public String getImageUrl() { return imageUrl; }
    public String getDescription() { return description; }
    public String getYear() { return year; }
    public String getPages() { return pages; }
    public String getPublisher() { return publisher; }
}
