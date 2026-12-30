
package com.together.backend.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.together.backend.entity.Task;

public class TaskResponse {

    private Long id;
    private String title;
    private String description;
    private String category;
    private String time;
    private String priority;
    private boolean completed;
    private LocalDate dueDate;
    private LocalDateTime createdAt;

    public TaskResponse(Task task) {
        this.id = task.getId();
        this.title = task.getTitle();
        this.description = task.getDescription();
        this.category = task.getCategory();
        this.time = task.getTime();
        this.priority = task.getPriority();
        this.completed = task.isCompleted();
        this.dueDate = task.getDueDate();
        this.createdAt = task.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getTime() {
        return time;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
