
package com.together.backend.service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.together.backend.dto.TaskHistoryResponse;
import com.together.backend.entity.TaskHistory;
import com.together.backend.entity.User;
import com.together.backend.repository.TaskHistoryRepository;

@Service
@Transactional(readOnly = true)
public class TaskHistoryService {

    private final TaskHistoryRepository taskHistoryRepository;

    public TaskHistoryService(TaskHistoryRepository taskHistoryRepository) {
        this.taskHistoryRepository = taskHistoryRepository;
    }

    private User getLoggedInUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return (User) authentication.getPrincipal();
    }

    public List<TaskHistoryResponse> getMyHistory() {

        User user = getLoggedInUser();

        return taskHistoryRepository
                .findByUserOrderByCompletedAtDesc(user)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private TaskHistoryResponse convertToResponse(TaskHistory history) {

        return new TaskHistoryResponse(
                history.getId(),
                history.getTaskTitle(),
                history.getCategory(),
                history.getActivityType(),
                history.getCompletedAt()
        );
    }
}
