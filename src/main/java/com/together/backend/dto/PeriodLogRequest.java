
package com.together.backend.dto;

import java.time.LocalDate;

public class PeriodLogRequest {

    private LocalDate startDate;
    private LocalDate endDate;
    private Integer cycleLength;
    private Integer periodLength;

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Integer getCycleLength() { return cycleLength; }
    public void setCycleLength(Integer cycleLength) {
        this.cycleLength = cycleLength;
    }

    public Integer getPeriodLength() { return periodLength; }
    public void setPeriodLength(Integer periodLength) {
        this.periodLength = periodLength;
    }
}