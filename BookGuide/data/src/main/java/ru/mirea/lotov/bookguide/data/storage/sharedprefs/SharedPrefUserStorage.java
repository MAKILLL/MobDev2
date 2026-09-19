package ru.mirea.lotov.bookguide.data.storage.sharedprefs;

import android.content.Context;
import android.content.SharedPreferences;

import java.time.LocalDate;

import ru.mirea.lotov.bookguide.data.storage.models.UserPrefsModel;

public class SharedPrefUserStorage implements UserStorage {
    private static final String PREFS_NAME = "bookguide_user_prefs";
    private static final String KEY_UID = "user_uid";
    private static final String KEY_EMAIL = "user_email";
    private static final String KEY_GUEST = "user_guest";
    private static final String KEY_DATE = "user_login_date";

    private final SharedPreferences prefs;

    public SharedPrefUserStorage(Context context) {
        this.prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    @Override
    public void saveUser(UserPrefsModel user) {
        prefs.edit()
                .putString(KEY_UID, user.getUid())
                .putString(KEY_EMAIL, user.getEmail())
                .putBoolean(KEY_GUEST, user.isGuest())
                .putString(KEY_DATE, user.getLoginDate())
                .apply();
    }

    @Override
    public UserPrefsModel getUser() {
        String uid = prefs.getString(KEY_UID, "guest");
        String email = prefs.getString(KEY_EMAIL, "Гость");
        boolean isGuest = prefs.getBoolean(KEY_GUEST, true);
        String date = prefs.getString(KEY_DATE, LocalDate.now().toString());
        return new UserPrefsModel(uid, email, isGuest, date);
    }

    @Override
    public void clear() {
        prefs.edit().clear().apply();
    }
}
