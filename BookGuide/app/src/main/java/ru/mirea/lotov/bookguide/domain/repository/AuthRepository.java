package ru.mirea.lotov.bookguide.domain.repository;

import ru.mirea.lotov.bookguide.domain.models.UserProfile;

public interface AuthRepository {
    interface AuthCallback {
        void onSuccess(UserProfile profile);
        void onError(String message);
    }

    void login(String email, String password, AuthCallback callback);
    void register(String email, String password, AuthCallback callback);
    void loginAsGuest();
    void logout();
    UserProfile getCurrentUser();
}
