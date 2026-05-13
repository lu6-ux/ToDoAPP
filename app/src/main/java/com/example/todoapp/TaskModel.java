package com.example.todoapp;

public class TaskModel {

    int id;
    String task;
    int status;

    // ✅ Constructor
    public TaskModel(int id, String task, int status) {
        this.id = id;
        this.task = task;
        this.status = status;
    }

    // getters
    public int getId() {
        return id;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}