package ru.mirea.lotov.bookguide.data.storage.sharedprefs;

import ru.mirea.lotov.bookguide.data.storage.models.UserPrefsModel;

public interface UserStorage {
    void saveUser(UserPrefsModel user);
    UserPrefsModel getUser();
    void clear();
}
