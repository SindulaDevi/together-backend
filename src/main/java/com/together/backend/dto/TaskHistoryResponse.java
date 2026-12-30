
package com.together.backend.dto;

import java.time.LocalDateTime;

public class TaskHistoryResponse {

    private Long id;
    private String taskTitle;
    private String category;
    private String activityType;
    private LocalDateTime completedAt;

    public TaskHistoryResponse(
            Long id,
            String taskTitle,
            String category,
            String activityType,
            LocalDateTime completedAt) {

        this.id = id;
        this.taskTitle = taskTitle;
        this.category = category;
        this.activityType = activityType;
        this.completedAt = completedAt;
    }

    public Long getId() {
        return id;
    }

    public String getTaskTitle() {
        return taskTitle;
    }

    public String getCategory() {
        return category;
    }

    public String getActivityType() {
        return activityType;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }
}
