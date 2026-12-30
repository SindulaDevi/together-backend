
package com.together.backend.service;

import com.together.backend.dto.PeriodLogRequest;

import com.together.backend.dto.PeriodLogResponse;
import com.together.backend.entity.PeriodLog;
import com.together.backend.entity.User;
import com.together.backend.repository.PeriodLogRepository;
import com.together.backend.repository.UserRepository;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.together.backend.exception.ResourceNotFoundException;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class PeriodLogService {

    private final PeriodLogRepository periodLogRepository;
    private final UserRepository userRepository;

    public PeriodLogService(PeriodLogRepository periodLogRepository,
                            UserRepository userRepository) {
        this.periodLogRepository = periodLogRepository;
        this.userRepository = userRepository;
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


    private void validate(PeriodLogRequest request) {
        if (request.getStartDate() == null) {
            throw new RuntimeException("Start date is required");
        }

        if (request.getStartDate().isAfter(LocalDate.now())) {
            throw new RuntimeException("Start date cannot be in the future");
        }

        if (request.getEndDate() != null &&
            request.getEndDate().isBefore(request.getStartDate())) {
            throw new RuntimeException("End date cannot be before start date");
        }

        if (request.getCycleLength() != null &&
            (request.getCycleLength() < 1 ||
             request.getCycleLength() > 90)) {
            throw new RuntimeException("Invalid cycle length");
        }

        if (request.getPeriodLength() != null &&
            (request.getPeriodLength() < 1 ||
             request.getPeriodLength() > 30)) {
            throw new RuntimeException("Invalid period length");
        }
    }

    private PeriodLogResponse toResponse(PeriodLog log) {
        return new PeriodLogResponse(
            log.getId(),
            log.getStartDate(),
            log.getEndDate(),
            log.getCycleLength(),
            log.getPeriodLength(),
            log.getCreatedAt()
        );
    }

    public PeriodLogResponse createPeriod(PeriodLogRequest request) {
        validate(request);

        User user = getCurrentUser();

        if (periodLogRepository.existsByUserAndStartDate(
                user, request.getStartDate())) {
            throw new RuntimeException("This period date is already recorded");
        }

        PeriodLog log = new PeriodLog();
        log.setStartDate(request.getStartDate());
        log.setEndDate(request.getEndDate());
        log.setCycleLength(request.getCycleLength());
        log.setPeriodLength(request.getPeriodLength());
        log.setUser(user);

        return toResponse(periodLogRepository.save(log));
    }

    @Transactional(readOnly = true)
    public List<PeriodLogResponse> getMyPeriods() {
        User user = getCurrentUser();

        return periodLogRepository
            .findByUserOrderByStartDateDesc(user)
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public PeriodLogResponse updatePeriod(
            Long id, PeriodLogRequest request) {

        validate(request);

        User user = getCurrentUser();

        PeriodLog log = periodLogRepository.findByIdAndUser(id, user)
            .orElseThrow(() -> new ResourceNotFoundException("Period record not found"));

        if (!log.getStartDate().equals(request.getStartDate()) &&
            periodLogRepository.existsByUserAndStartDate(
                user, request.getStartDate())) {
            throw new RuntimeException("This period date is already recorded");
        }

        log.setStartDate(request.getStartDate());
        log.setEndDate(request.getEndDate());
        log.setCycleLength(request.getCycleLength());
        log.setPeriodLength(request.getPeriodLength());

        return toResponse(periodLogRepository.save(log));
    }

    public void deletePeriod(Long id) {
        User user = getCurrentUser();

        PeriodLog log = periodLogRepository.findByIdAndUser(id, user)
            .orElseThrow(() -> new ResourceNotFoundException("Period record not found"));

        periodLogRepository.delete(log);
    }
}