package ru.mirea.lotov.bookguide.domain.repository;

import ru.mirea.lotov.bookguide.domain.models.RecognitionResult;

public interface BookClassifierRepository {
    RecognitionResult recognizeCover(String imagePath);
}
