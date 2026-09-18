package ru.mirea.lotov.movieproject.domain.repository;

import ru.mirea.lotov.movieproject.domain.models.Movie;

// Интерфейс лежит в domain, чтобы use-case не зависели от деталей хранения в data
public interface MovieRepository {
    boolean saveMovie(Movie movie);
    Movie getMovie();
}
