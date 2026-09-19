package ru.mirea.lotov.movieproject.domain.repository;

import ru.mirea.lotov.movieproject.domain.models.Movie;

public interface MovieRepository {
    boolean saveMovie(Movie movie);
    Movie getMovie();
}
