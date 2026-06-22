package com.studytracker;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final TaskService taskService = new TaskService();

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        System.out.println("欢迎使用 Java 学习任务追踪器");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addTask();
                case "2" -> listTasks();
                case "3" -> completeTask();
                case "4" -> deleteTask();
                case "5" -> searchTasks();
                case "0" -> {
                    taskService.saveTasks();
                    running = false;
                }
                default -> System.out.println("请输入菜单中存在的编号。");
            }
        }

        System.out.println("再见，记得保持小步提交。");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1. 添加任务");
        System.out.println("2. 查看任务");
        System.out.println("3. 完成任务");
        System.out.println("4. 删除任务");
        System.out.println("5. 按关键词搜索菜单");
        System.out.println("0. 退出");
        System.out.print("请选择：");
    }

    private void addTask()  {
        System.out.print("任务标题：");
        String title = scanner.nextLine().trim();
        if (title.isBlank()) {
            System.out.println("任务标题不能为空。");
            return;
        }
        Task task = taskService.addTask(title);
        System.out.println("已添加：" + task);
    }

    private void listTasks() {
        List<Task> tasks = taskService.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("还没有任务。");
            return;
        }

        tasks.forEach(System.out::println);
    }

    private void completeTask() {
        System.out.print("要完成的任务编号：");
        String input = scanner.nextLine().trim();

       /* try {
            int id = Integer.parseInt(input);
            boolean completed = taskService.completeTask(id);
            System.out.println(completed ? "任务已完成。" : "没有找到该任务。");
        } catch (NumberFormatException exception) {
            System.out.println("任务编号必须是整数。");
        }*/
        int id = processTaskId(input);
        if (id == 0) return;
        boolean completed = taskService.completeTask(id);
        System.out.println(completed ? "任务已完成。" : "没有找到该任务。");
    }

    private void deleteTask() {
        System.out.print("要删除的任务编号：");
        String input = scanner.nextLine().trim();

        /*try {
            int id = Integer.parseInt(input);
            boolean deleted = taskService.deleteTask(id);
            System.out.println(deleted ? "任务已删除。" : "没有找到该任务。");
        } catch (NumberFormatException exception) {
            System.out.println("任务编号必须是整数。");
        }*/
        int id = processTaskId(input);
        if (id == 0) return;
        boolean deleted = taskService.deleteTask(id);
        System.out.println(deleted ? "任务已删除。" : "没有找到该任务。");
    }

    private void searchTasks() {
        System.out.print("请输入关键词：");
        String keyword = scanner.nextLine().trim();
        if (keyword.isBlank()) {
            System.out.println("关键词不能为空。");
            return;
        }
        List<Task> tasks = taskService.searchTasks(keyword);
        if (tasks.isEmpty()) {
            System.out.println("没有找到匹配的任务。");
        } else {
            tasks.forEach(System.out::println);
        }
    }

    public int processTaskId(String input) {
        try {
            int id = Integer.parseInt(input);
            return id;
        } catch (NumberFormatException exception) {
            System.out.println("任务编号必须是整数。");
            return 0;
        }
    }


}

