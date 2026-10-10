package ru.mirea.lotov.recyclerviewapp;

public class HistoricalEvent {
    private final String title;
    private final String description;
    private final String iconName;

    public HistoricalEvent(String title, String description, String iconName) {
        this.title = title;
        this.description = description;
        this.iconName = iconName;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getIconName() { return iconName; }
}
