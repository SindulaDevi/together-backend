
package com.together.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.together.backend.dto.TaskHistoryResponse;
import com.together.backend.service.TaskHistoryService;

@RestController
@RequestMapping("/api/history")
public class TaskHistoryController {

    private final TaskHistoryService taskHistoryService;

    public TaskHistoryController(TaskHistoryService taskHistoryService) {
        this.taskHistoryService = taskHistoryService;
    }

    @GetMapping
    public ResponseEntity<List<TaskHistoryResponse>> getMyHistory() {

        return ResponseEntity.ok(taskHistoryService.getMyHistory());
    }
}
