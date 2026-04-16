package com.example.smartschedule.data.model;

public class ScheduleItem {
    private long id;
    private String title;
    private String notes;
    private String category;
    private String location;
    private long triggerAtMillis;
    private int priority;
    private boolean completed;

    public ScheduleItem(long id, String title, String notes, String category, String location,
                        long triggerAtMillis, int priority, boolean completed) {
        this.id = id;
        this.title = title;
        this.notes = notes;
        this.category = category;
        this.location = location;
        this.triggerAtMillis = triggerAtMillis;
        this.priority = priority;
        this.completed = completed;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public String getCategory() {
        return category;
    }

    public String getLocation() {
        return location;
    }

    public long getTriggerAtMillis() {
        return triggerAtMillis;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
