package ru.mirea.lotov.bookguide.data.repository;

import android.content.Context;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.time.LocalDate;

import ru.mirea.lotov.bookguide.data.storage.models.UserPrefsModel;
import ru.mirea.lotov.bookguide.data.storage.sharedprefs.UserStorage;
import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.domain.repository.AuthRepository;

public class AuthRepositoryImpl implements AuthRepository {
    private final Context appContext;
    private final UserStorage userStorage;

    public AuthRepositoryImpl(Context context, UserStorage userStorage) {
        this.appContext = context.getApplicationContext();
        this.userStorage = userStorage;
    }

    // Если google-services.json добавлен в модуль app, работает FirebaseAuth;
    // иначе используется локальное сохранение в SharedPreferences, чтобы проект не падал без конфига
    private FirebaseAuth getFirebaseAuthOrNull() {
        if (FirebaseApp.getApps(appContext).isEmpty()) {
            return null;
        }
        return FirebaseAuth.getInstance();
    }

    @Override
    public void login(String email, String password, AuthCallback callback) {
        FirebaseAuth firebaseAuth = getFirebaseAuthOrNull();
        if (firebaseAuth != null) {
            firebaseAuth.signInWithEmailAndPassword(email, password)
                    .addOnSuccessListener(result -> {
                        FirebaseUser user = result.getUser();
                        String uid = user != null ? user.getUid() : "fb-user";
                        UserProfile profile = new UserProfile(uid, email, false);
                        saveToPrefs(profile);
                        callback.onSuccess(profile);
                    })
                    .addOnFailureListener(e -> callback.onError(e.getMessage()));
        } else {
            UserProfile profile = new UserProfile("local-" + Math.abs(email.hashCode()), email, false);
            saveToPrefs(profile);
            callback.onSuccess(profile);
        }
    }

    @Override
    public void register(String email, String password, AuthCallback callback) {
        FirebaseAuth firebaseAuth = getFirebaseAuthOrNull();
        if (firebaseAuth != null) {
            firebaseAuth.createUserWithEmailAndPassword(email, password)
                    .addOnSuccessListener(result -> {
                        FirebaseUser user = result.getUser();
                        String uid = user != null ? user.getUid() : "fb-user";
                        UserProfile profile = new UserProfile(uid, email, false);
                        saveToPrefs(profile);
                        callback.onSuccess(profile);
                    })
                    .addOnFailureListener(e -> callback.onError(e.getMessage()));
        } else {
            UserProfile profile = new UserProfile("local-" + Math.abs(email.hashCode()), email, false);
            saveToPrefs(profile);
            callback.onSuccess(profile);
        }
    }

    @Override
    public void loginAsGuest() {
        FirebaseAuth firebaseAuth = getFirebaseAuthOrNull();
        if (firebaseAuth != null) {
            firebaseAuth.signOut();
        }
        saveToPrefs(new UserProfile("guest", "Гость", true));
    }

    @Override
    public void logout() {
        FirebaseAuth firebaseAuth = getFirebaseAuthOrNull();
        if (firebaseAuth != null) {
            firebaseAuth.signOut();
        }
        userStorage.clear();
    }

    @Override
    public UserProfile getCurrentUser() {
        UserPrefsModel stored = userStorage.getUser();
        return new UserProfile(stored.getUid(), stored.getEmail(), stored.isGuest());
    }

    private void saveToPrefs(UserProfile profile) {
        userStorage.saveUser(new UserPrefsModel(
                profile.getUid(),
                profile.getEmail(),
                profile.isGuest(),
                LocalDate.now().toString()
        ));
    }
}
