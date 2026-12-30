
package com.together.backend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(
    name = "shared_task_progress",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"shared_task_id", "user_id"}
        )
    }
)
public class SharedTaskProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shared_task_id", nullable = false)
    private SharedTask sharedTask;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private boolean completed = false;

    private LocalDateTime completedAt;

    public Long getId() {
        return id;
    }

    public SharedTask getSharedTask() {
        return sharedTask;
    }

    public void setSharedTask(SharedTask sharedTask) {
        this.sharedTask = sharedTask;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
        this.completedAt = completed ? LocalDateTime.now() : null;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }
}
