package com.studytracker;

public class Task {
    private final int id;
    private final String title;
    private boolean completed;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void complete() {
        completed = true;
    }

    @Override
    public String toString() {
        String status = completed ? "已完成" : "进行中";
        return "%d. [%s] %s".formatted(id, status, title);
    }
}

