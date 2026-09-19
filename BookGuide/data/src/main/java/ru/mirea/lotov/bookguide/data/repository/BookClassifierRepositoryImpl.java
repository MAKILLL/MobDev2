package ru.mirea.lotov.bookguide.data.repository;

import ru.mirea.lotov.bookguide.domain.models.RecognitionResult;
import ru.mirea.lotov.bookguide.domain.repository.BookClassifierRepository;

public class BookClassifierRepositoryImpl implements BookClassifierRepository {
    @Override
    public RecognitionResult recognizeCover(String imagePath) {
        return new RecognitionResult("Программирование / IT-литература (TFLite mock)", 0.91f);
    }
}
