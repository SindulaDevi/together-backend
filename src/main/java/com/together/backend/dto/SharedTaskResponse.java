
package com.together.backend.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class SharedTaskResponse {

    private Long id;
    private String title;
    private String description;
    private String category;
    private LocalDate dueDate;
    private LocalDateTime createdAt;

    private Long createdById;
    private String createdByName;

    private Long friendId;
    private String friendName;

    private boolean myCompleted;
    private boolean friendCompleted;
    private boolean completed;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getCreatedById() {
        return createdById;
    }

    public void setCreatedById(Long createdById) {
        this.createdById = createdById;
    }

    public String getCreatedByName() {
        return createdByName;
    }

    public void setCreatedByName(String createdByName) {
        this.createdByName = createdByName;
    }

    public Long getFriendId() {
        return friendId;
    }

    public void setFriendId(Long friendId) {
        this.friendId = friendId;
    }

    public String getFriendName() {
        return friendName;
    }

    public void setFriendName(String friendName) {
        this.friendName = friendName;
    }

    public boolean isMyCompleted() {
        return myCompleted;
    }

    public void setMyCompleted(boolean myCompleted) {
        this.myCompleted = myCompleted;
    }

    public boolean isFriendCompleted() {
        return friendCompleted;
    }

    public void setFriendCompleted(boolean friendCompleted) {
        this.friendCompleted = friendCompleted;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
