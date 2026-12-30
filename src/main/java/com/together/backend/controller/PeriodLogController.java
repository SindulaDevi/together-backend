
package com.together.backend.controller;

import com.together.backend.dto.PeriodLogRequest;
import com.together.backend.dto.PeriodLogResponse;
import com.together.backend.service.PeriodLogService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/periods")
public class PeriodLogController {

    private final PeriodLogService periodLogService;

    public PeriodLogController(PeriodLogService periodLogService) {
        this.periodLogService = periodLogService;
    }

    @PostMapping
    public ResponseEntity<PeriodLogResponse> createPeriod(
            @RequestBody PeriodLogRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(periodLogService.createPeriod(request));
    }

    @GetMapping
    public ResponseEntity<List<PeriodLogResponse>> getMyPeriods() {
        return ResponseEntity.ok(periodLogService.getMyPeriods());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeriodLogResponse> updatePeriod(
            @PathVariable Long id,
            @RequestBody PeriodLogRequest request) {

        return ResponseEntity.ok(
            periodLogService.updatePeriod(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePeriod(@PathVariable Long id) {
        periodLogService.deletePeriod(id);
        return ResponseEntity.noContent().build();
    }
}