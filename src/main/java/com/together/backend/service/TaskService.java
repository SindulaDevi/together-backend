
package com.together.backend.service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.together.backend.entity.Task;
import com.together.backend.entity.User;
import com.together.backend.repository.TaskRepository;
import com.together.backend.entity.TaskHistory;
import com.together.backend.repository.TaskHistoryRepository;


@Service
public class TaskService {

    private final TaskRepository taskRepository;
    
    private final TaskHistoryRepository taskHistoryRepository;
    
    public TaskService(TaskRepository taskRepository, TaskHistoryRepository taskHistoryRepository) {
        this.taskRepository = taskRepository;
        this.taskHistoryRepository = taskHistoryRepository;
    }

    // Get the currently logged-in user
    private User getLoggedInUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return (User) authentication.getPrincipal();
    }

    // Create a new task
    public Task createTask(Task task) {
        User user = getLoggedInUser();

        task.setUser(user);
        task.setCompleted(false);

        return taskRepository.save(task);
    }

    // Get only the logged-in user's tasks
    public List<Task> getMyTasks() {
        User user = getLoggedInUser();

        return taskRepository.findByUser(user);
    }

    // Update an existing task
    public Task updateTask(Long taskId, Task updatedTask) {
        User user = getLoggedInUser();

        Task existingTask = taskRepository
                .findByIdAndUser(taskId, user)
                .orElseThrow(() ->
                        new IllegalArgumentException("Task not found"));

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setCategory(updatedTask.getCategory());
        existingTask.setTime(updatedTask.getTime());
        existingTask.setPriority(updatedTask.getPriority());
        existingTask.setDueDate(updatedTask.getDueDate());

        return taskRepository.save(existingTask);
    }

    // Mark a task as completed
 // Mark a task as completed and save history
    public Task completeTask(Long taskId) {

        User user = getLoggedInUser();

        Task task = taskRepository
                .findByIdAndUser(taskId, user)
                .orElseThrow(() ->
                        new IllegalArgumentException("Task not found"));

        // Avoid duplicate history records
        if (!task.isCompleted()) {

            task.setCompleted(true);

            TaskHistory history = new TaskHistory();
            history.setTaskTitle(task.getTitle());
            history.setCategory(task.getCategory());
            history.setActivityType("PERSONAL");
            history.setUser(user);

            taskHistoryRepository.save(history);
        }

        return taskRepository.save(task);
    }

    // Delete a task belonging to the logged-in user
    public void deleteTask(Long taskId) {
        User user = getLoggedInUser();

        Task task = taskRepository
                .findByIdAndUser(taskId, user)
                .orElseThrow(() ->
                        new IllegalArgumentException("Task not found"));

        taskRepository.delete(task);
    }
}
