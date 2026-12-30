
package com.together.backend.service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.together.backend.dto.ReminderRequest;
import com.together.backend.dto.ReminderResponse;
import com.together.backend.entity.Reminder;
import com.together.backend.entity.User;
import com.together.backend.exception.ResourceNotFoundException;
import com.together.backend.repository.ReminderRepository;

@Service
public class ReminderService {

    private final ReminderRepository reminderRepository;

    public ReminderService(ReminderRepository reminderRepository) {
        this.reminderRepository = reminderRepository;
    }

    private User getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null ||
                !authentication.isAuthenticated() ||
                !(authentication.getPrincipal() instanceof User)) {
            throw new RuntimeException("User is not authenticated");
        }

        return (User) authentication.getPrincipal();
    }

    private ReminderResponse convertToResponse(Reminder reminder) {
        return new ReminderResponse(
                reminder.getId(),
                reminder.getTitle(),
                reminder.getDescription(),
                reminder.getReminderTime(),
                reminder.isCompleted(),
                reminder.getRepeatType(),
                reminder.getCreatedAt()
        );
    }

    @Transactional
    public ReminderResponse createReminder(ReminderRequest request) {

        User user = getCurrentUser();

        Reminder reminder = new Reminder();
        reminder.setTitle(request.getTitle());
        reminder.setDescription(request.getDescription());
        reminder.setReminderTime(request.getReminderTime());
        reminder.setRepeatType(request.getRepeatType());
        reminder.setUser(user);

        Reminder saved = reminderRepository.save(reminder);

        return convertToResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ReminderResponse> getMyReminders() {

        User user = getCurrentUser();

        return reminderRepository
                .findByUserOrderByReminderTimeAsc(user)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Transactional
    public ReminderResponse updateReminder(Long id, ReminderRequest request) {

        User user = getCurrentUser();

        Reminder reminder = reminderRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Reminder not found"));

        reminder.setTitle(request.getTitle());
        reminder.setDescription(request.getDescription());
        reminder.setReminderTime(request.getReminderTime());
        reminder.setRepeatType(request.getRepeatType());

        return convertToResponse(reminderRepository.save(reminder));
    }

    @Transactional
    public ReminderResponse updateCompletion(Long id, boolean completed) {

        User user = getCurrentUser();

        Reminder reminder = reminderRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Reminder not found"));

        reminder.setCompleted(completed);

        return convertToResponse(reminderRepository.save(reminder));
    }

    @Transactional
    public void deleteReminder(Long id) {

        User user = getCurrentUser();

        Reminder reminder = reminderRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Reminder not found"));

        reminderRepository.delete(reminder);
    }
}
