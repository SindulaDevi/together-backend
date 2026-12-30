
package com.together.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.together.backend.dto.SharedTaskRequest;
import com.together.backend.dto.SharedTaskResponse;
import com.together.backend.service.SharedTaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/shared-tasks")
public class SharedTaskController {

    private final SharedTaskService sharedTaskService;

    public SharedTaskController(SharedTaskService sharedTaskService) {
        this.sharedTaskService = sharedTaskService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SharedTaskResponse createSharedTask(
            @Valid @RequestBody SharedTaskRequest request) {

        return sharedTaskService.createSharedTask(request);
    }

    @GetMapping
    public List<SharedTaskResponse> getMySharedTasks() {
        return sharedTaskService.getMySharedTasks();
    }

    @PatchMapping("/{taskId}/progress")
    public SharedTaskResponse updateMyProgress(
            @PathVariable Long taskId,
            @RequestParam boolean completed) {

        return sharedTaskService.updateMyProgress(taskId, completed);
    }
}
