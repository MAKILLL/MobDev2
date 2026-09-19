package ru.mirea.lotov.movieproject.data.repository;

import java.time.LocalDate;

import ru.mirea.lotov.movieproject.data.storage.MovieStorage;
import ru.mirea.lotov.movieproject.data.storage.models.Movie;
import ru.mirea.lotov.movieproject.domain.repository.MovieRepository;

public class MovieRepositoryImpl implements MovieRepository {
    private final MovieStorage movieStorage;

    public MovieRepositoryImpl(MovieStorage movieStorage) {
        this.movieStorage = movieStorage;
    }

    @Override
    public boolean saveMovie(ru.mirea.lotov.movieproject.domain.models.Movie movie) {
        return movieStorage.save(mapToStorage(movie));
    }

    @Override
    public ru.mirea.lotov.movieproject.domain.models.Movie getMovie() {
        return mapToDomain(movieStorage.get());
    }

    // Мапперы преобразуют модели между слоем domain и локальным хранилищем
    private Movie mapToStorage(ru.mirea.lotov.movieproject.domain.models.Movie movie) {
        return new Movie(movie.getId(), movie.getName(), LocalDate.now().toString());
    }

    private ru.mirea.lotov.movieproject.domain.models.Movie mapToDomain(Movie movie) {
        return new ru.mirea.lotov.movieproject.domain.models.Movie(movie.getId(), movie.getName());
    }
}
