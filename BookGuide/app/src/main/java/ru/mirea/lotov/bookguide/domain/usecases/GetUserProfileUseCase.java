package ru.mirea.lotov.bookguide.domain.usecases;

import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.domain.repository.AuthRepository;

public class GetUserProfileUseCase {
    private final AuthRepository authRepository;

    public GetUserProfileUseCase(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public UserProfile execute() {
        return authRepository.getCurrentUser();
    }
}
