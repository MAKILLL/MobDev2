package ru.mirea.lotov.bookguide.presentation;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.domain.repository.AuthRepository;
import ru.mirea.lotov.bookguide.domain.usecases.LoginUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.RegisterUseCase;

public class AuthViewModel extends ViewModel {
    private final LoginUseCase loginUseCase;
    private final RegisterUseCase registerUseCase;

    private final MutableLiveData<UserProfile> authSuccess = new MutableLiveData<>();
    private final MutableLiveData<String> authError = new MutableLiveData<>();

    public AuthViewModel(AuthRepository authRepository) {
        this.loginUseCase = new LoginUseCase(authRepository);
        this.registerUseCase = new RegisterUseCase(authRepository);
    }

    public LiveData<UserProfile> getAuthSuccess() {
        return authSuccess;
    }

    public LiveData<String> getAuthError() {
        return authError;
    }

    public void login(String email, String password) {
        loginUseCase.execute(email, password, new AuthRepository.AuthCallback() {
            @Override
            public void onSuccess(UserProfile profile) {
                authSuccess.postValue(profile);
            }

            @Override
            public void onError(String message) {
                authError.postValue(message);
            }
        });
    }

    public void register(String email, String password) {
        registerUseCase.execute(email, password, new AuthRepository.AuthCallback() {
            @Override
            public void onSuccess(UserProfile profile) {
                authSuccess.postValue(profile);
            }

            @Override
            public void onError(String message) {
                authError.postValue(message);
            }
        });
    }

    public void loginAsGuest() {
        loginUseCase.loginAsGuest();
        authSuccess.setValue(new UserProfile("guest", "Гость", true));
    }
}
