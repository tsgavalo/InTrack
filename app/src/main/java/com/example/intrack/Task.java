package com.example.intrack;

public class Task {
    private String name;
    private String category;
    private boolean isCompleted;

    public Task(String name, boolean completed) {
        this.name = name;
        this.category = category;
        this.isCompleted = false;
    }

    public String getName() {
        return name;
    }

    public void setText(String text) {
        this.name = text;
    }

    public boolean isCompleted() {
        return isCompleted;
    }
    public String getCategory() {return category;}

    public void setCompleted(boolean completed) {
        this.isCompleted = completed;
    }
}
