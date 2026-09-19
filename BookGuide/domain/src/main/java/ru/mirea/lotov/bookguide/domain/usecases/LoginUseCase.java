package ru.mirea.lotov.bookguide.domain.usecases;

import ru.mirea.lotov.bookguide.domain.repository.AuthRepository;

public class LoginUseCase {
    private final AuthRepository authRepository;

    public LoginUseCase(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public void execute(String email, String password, AuthRepository.AuthCallback callback) {
        if (email == null || email.trim().isEmpty() || password == null || password.length() < 6) {
            callback.onError("Введите email и пароль (минимум 6 символов)");
            return;
        }
        authRepository.login(email.trim(), password, callback);
    }

    public void loginAsGuest() {
        authRepository.loginAsGuest();
    }
}
