
package com.together.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.together.backend.dto.TaskRequest;
import com.together.backend.dto.TaskResponse;
import com.together.backend.entity.Task;
import com.together.backend.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Create a new task
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody TaskRequest request) {

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCategory(request.getCategory());
        task.setTime(request.getTime());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        Task savedTask = taskService.createTask(task);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new TaskResponse(savedTask));
    }

    // Get all tasks belonging to the logged-in user
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getMyTasks() {

        List<TaskResponse> tasks = taskService.getMyTasks()
                .stream()
                .map(TaskResponse::new)
                .toList();

        return ResponseEntity.ok(tasks);
    }

    // Update an existing task
    @PutMapping("/{taskId}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long taskId,
            @Valid @RequestBody TaskRequest request) {

        Task updatedTask = new Task();

        updatedTask.setTitle(request.getTitle());
        updatedTask.setDescription(request.getDescription());
        updatedTask.setCategory(request.getCategory());
        updatedTask.setTime(request.getTime());
        updatedTask.setPriority(request.getPriority());
        updatedTask.setDueDate(request.getDueDate());

        Task savedTask = taskService.updateTask(taskId, updatedTask);

        return ResponseEntity.ok(new TaskResponse(savedTask));
    }

    // Mark a task as completed
    @PatchMapping("/{taskId}/complete")
    public ResponseEntity<TaskResponse> completeTask(
            @PathVariable Long taskId) {

        Task completedTask = taskService.completeTask(taskId);

        return ResponseEntity.ok(new TaskResponse(completedTask));
    }

    // Delete an existing task
    @DeleteMapping("/{taskId}")
    public ResponseEntity<String> deleteTask(
            @PathVariable Long taskId) {

        taskService.deleteTask(taskId);

        return ResponseEntity.ok("Task deleted successfully!");
    }
}
