package com.studytracker;


import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;

public class Task {
    private final int id;
    private final String title;
    private boolean completed;
    private LocalDateTime createdAt;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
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
        String timeStr = createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        return "%d. [%s] %s (%s)".formatted(id, status, title, timeStr);
    }

    public String toFileFormat(){
        String encodedTitle = Base64.getEncoder().encodeToString(title.getBytes(StandardCharsets.UTF_8));
        return id + "," + encodedTitle + "," + completed + "," + createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    public static Task fromFileFormat(String line) {
        String parts[] = line.split(",", 4);
        if(parts.length != 4){
            throw new IllegalArgumentException("Invalid line format: " + line);
        }
        int id = Integer.parseInt(parts[0]);
        String title = new String(Base64.getDecoder().decode(parts[1]), StandardCharsets.UTF_8);
        if (!parts[2].equals("true") && !parts[2].equals("false")) {
            throw new IllegalArgumentException("Invalid completed value: " + parts[2]);
        }
        boolean completed = Boolean.parseBoolean(parts[2]);
        Task task = new Task(id, title);
        task.completed = completed;
        task.createdAt = LocalDateTime.parse(parts[3], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        return task;
    }

}

