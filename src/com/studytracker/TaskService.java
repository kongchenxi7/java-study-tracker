package com.studytracker;

import java.io.*;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;

public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public TaskService() {
       loadTasks();
    }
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
        return tasks.removeIf(task -> task.getId() == id);
    }

    public int processTaskId(String input) {
        try {
            int id = Integer.parseInt(input);
            return id;
        } catch (NumberFormatException exception) {
            System.out.println("任务编号必须是整数。");
        }
    }

    public List<Task> searchTasks(String keyword) {
        List<Task> searchedTasks = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                searchedTasks.add(task);
            }
        }
        return List.copyOf(searchedTasks);
    }

    public void saveTasks(){
        try(PrintWriter writer = new PrintWriter(new FileWriter("data/tasks.txt"))) {
            for(Task task : tasks){
                writer.println(task.toFileFormat());
            }
            writer.println("NEXT_ID:" + nextId);
        } catch (IOException e) {
            //throw new RuntimeException(e);
            System.err.println("保存任务失败: " + e.getMessage());
        }
    }

    public void loadTasks() {
        File file = new File("data/tasks.txt");
        if(!file.exists()){
            return;
        }
        try(BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                try {
                    if (line.startsWith("NEXT_ID:")) {
                        nextId = Integer.parseInt(line.substring(8));
                    }else {
                        Task task = Task.fromFileFormat(line);
                        tasks.add(task);
                    }
                } catch (RuntimeException exception) {
                    System.err.printf("跳过第 %d 行损坏数据：%s%n", lineNumber, exception.getMessage());
                }
            }
        } catch (IOException e) {
            //throw new RuntimeException(e);
            System.err.println("加载任务失败: " + e.getMessage());
        }
    }
}

