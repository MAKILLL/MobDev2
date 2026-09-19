package ru.mirea.lotov.bookguide.domain.usecases;

import ru.mirea.lotov.bookguide.domain.models.RecognitionResult;
import ru.mirea.lotov.bookguide.domain.repository.BookClassifierRepository;

public class RecognizeBookCoverUseCase {
    private final BookClassifierRepository classifierRepository;

    public RecognizeBookCoverUseCase(BookClassifierRepository classifierRepository) {
        this.classifierRepository = classifierRepository;
    }

    public RecognitionResult execute(String imagePath) {
        return classifierRepository.recognizeCover(imagePath);
    }
}
