package com.example.todoappfx;

public class Task {
    private String title;
    private boolean isDone;
    private String priority;

    public Task(String title, String priority) {
        this.title = title;
        this.priority = priority;
        this.isDone = false;
    }

    public String getTitle()    { return title; }
    public String getPriority() { return priority; }
    public boolean isDone()     { return isDone; }

    public void markDone() {
        this.isDone = true;
    }

    @Override
    public String toString() {
        String status = isDone ? "[DONE]" : "[PENDING]";
        return "[" + status + "] [" + priority + "] " + title;
    }
}
