package ru.mirea.lotov.bookguide.data.repository;

import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.domain.repository.AuthRepository;

// Тестовая заглушка для ПР1 (в ПР2 будет заменена на Firebase Auth + SharedPreferences)
public class AuthRepositoryImpl implements AuthRepository {
    private UserProfile currentUser = new UserProfile("guest", "Гость", true);

    @Override
    public void login(String email, String password, AuthCallback callback) {
        currentUser = new UserProfile("test-uid", email, false);
        callback.onSuccess(currentUser);
    }

    @Override
    public void register(String email, String password, AuthCallback callback) {
        currentUser = new UserProfile("test-uid", email, false);
        callback.onSuccess(currentUser);
    }

    @Override
    public void loginAsGuest() {
        currentUser = new UserProfile("guest", "Гость", true);
    }

    @Override
    public void logout() {
        currentUser = new UserProfile("guest", "Гость", true);
    }

    @Override
    public UserProfile getCurrentUser() {
        return currentUser;
    }
}
