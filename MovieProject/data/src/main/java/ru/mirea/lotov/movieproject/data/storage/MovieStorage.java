package ru.mirea.lotov.movieproject.data.storage;

import ru.mirea.lotov.movieproject.data.storage.models.Movie;

public interface MovieStorage {
    Movie get();
    boolean save(Movie movie);
}
