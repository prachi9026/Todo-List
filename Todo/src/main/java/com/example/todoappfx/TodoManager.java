package com.example.todoappfx;

import java.util.*;
import java.io.*;

public class TodoManager {
    private ArrayList<Task> tasks = new ArrayList<>();
    private final String FILE_NAME = "tasks.txt";

    public void addTask(String title, String priority) {
        tasks.add(new Task(title, priority));
    }

    public void deleteTask(int index) {
        if (index < 1 || index > tasks.size()) return;
        tasks.remove(index - 1);
    }

    public void markDone(int index) {
        if (index < 1 || index > tasks.size()) return;
        tasks.get(index - 1).markDone();
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Task t : tasks) {
                writer.println(t.getTitle() + "," + t.getPriority() + "," + t.isDone());
            }
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                Task t = new Task(parts[0], parts[1]);
                if (parts[2].equals("true")) t.markDone();
                tasks.add(t);
            }
        } catch (IOException e) {
            System.out.println("Error loading: " + e.getMessage());
        }
    }

    public ArrayList<String> getTaskStrings() {
        ArrayList<String> list = new ArrayList<>();
        for (Task t : tasks) {
            list.add(t.toString());
        }
        return list;
    }
}