package ru.mirea.lotov.bookguide.data.storage.models;

public class UserPrefsModel {
    private final String uid;
    private final String email;
    private final boolean guest;
    private final String loginDate;

    public UserPrefsModel(String uid, String email, boolean guest, String loginDate) {
        this.uid = uid;
        this.email = email;
        this.guest = guest;
        this.loginDate = loginDate;
    }

    public String getUid() { return uid; }
    public String getEmail() { return email; }
    public boolean isGuest() { return guest; }
    public String getLoginDate() { return loginDate; }
}
