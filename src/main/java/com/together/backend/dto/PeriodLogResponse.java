
package com.together.backend.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PeriodLogResponse {

    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer cycleLength;
    private Integer periodLength;
    private LocalDateTime createdAt;

    public PeriodLogResponse(Long id, LocalDate startDate,
            LocalDate endDate, Integer cycleLength,
            Integer periodLength, LocalDateTime createdAt) {

        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.cycleLength = cycleLength;
        this.periodLength = periodLength;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public Integer getCycleLength() { return cycleLength; }
    public Integer getPeriodLength() { return periodLength; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}