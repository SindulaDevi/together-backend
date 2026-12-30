
package com.together.backend.dto;

import java.time.LocalDateTime;

public class ReminderResponse {

    private Long id;
    private String title;
    private String description;
    private LocalDateTime reminderTime;
    private boolean completed;
    private String repeatType;
    private LocalDateTime createdAt;

    public ReminderResponse(
            Long id,
            String title,
            String description,
            LocalDateTime reminderTime,
            boolean completed,
            String repeatType,
            LocalDateTime createdAt) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.reminderTime = reminderTime;
        this.completed = completed;
        this.repeatType = repeatType;
        this.createdAt = createdAt;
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

    public LocalDateTime getReminderTime() {
        return reminderTime;
    }

    public boolean isCompleted() {
        return completed;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public String getRepeatType() {
        return repeatType;
    }
}
