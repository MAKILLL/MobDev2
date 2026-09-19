package ru.mirea.lotov.bookguide.domain.usecases;

import ru.mirea.lotov.bookguide.domain.repository.AuthRepository;

public class RegisterUseCase {
    private final AuthRepository authRepository;

    public RegisterUseCase(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public void execute(String email, String password, AuthRepository.AuthCallback callback) {
        if (email == null || !email.contains("@") || password == null || password.length() < 6) {
            callback.onError("Некорректный email или короткий пароль");
            return;
        }
        authRepository.register(email.trim(), password, callback);
    }
}
