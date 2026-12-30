
package com.together.backend.dto;

import java.time.LocalDateTime;

public class EventResponse {

    private Long id;
    private String title;
    private LocalDateTime target;
    private LocalDateTime createdAt;

    public EventResponse(Long id, String title,
                         LocalDateTime target,
                         LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.target = target;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getTarget() {
        return target;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
