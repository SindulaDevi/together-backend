
package com.together.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.together.backend.dto.ReminderRequest;
import com.together.backend.dto.ReminderResponse;
import com.together.backend.service.ReminderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/reminders")
public class ReminderController {

    private final ReminderService reminderService;

    public ReminderController(ReminderService reminderService) {
        this.reminderService = reminderService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReminderResponse createReminder(
            @Valid @RequestBody ReminderRequest request) {

        return reminderService.createReminder(request);
    }

    @GetMapping
    public List<ReminderResponse> getMyReminders() {
        return reminderService.getMyReminders();
    }

    @PutMapping("/{id}")
    public ReminderResponse updateReminder(
            @PathVariable Long id,
            @Valid @RequestBody ReminderRequest request) {

        return reminderService.updateReminder(id, request);
    }

    @PatchMapping("/{id}/complete")
    public ReminderResponse updateCompletion(
            @PathVariable Long id,
            @RequestParam boolean completed) {

        return reminderService.updateCompletion(id, completed);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReminder(@PathVariable Long id) {
        reminderService.deleteReminder(id);
    }
}
