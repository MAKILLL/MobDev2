package ru.mirea.lotov.bookguide.domain.models;

public class UserProfile {
    private final String uid;
    private final String email;
    private final boolean guest;

    public UserProfile(String uid, String email, boolean guest) {
        this.uid = uid;
        this.email = email;
        this.guest = guest;
    }

    public String getUid() { return uid; }
    public String getEmail() { return email; }
    public boolean isGuest() { return guest; }
}
