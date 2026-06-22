package com.studytracker;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task addTask(String title) {
        Task task = new Task(nextId++, title);
        tasks.add(task);
        return task;
    }

    public List<Task> getAllTasks() {
        return List.copyOf(tasks);
    }

    public boolean completeTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.complete();
                return true;
            }
        }
        return false;
    }
    public boolean deleteTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                tasks.remove(task);
                return true;
            }
        }
        return false;
    }

    public List<Task> searchTasks(String keyword) {
        List<Task> tasks_searched = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                tasks_searched.add(task);
            }
        }
        return List.copyOf(tasks_searched);
    }
}

