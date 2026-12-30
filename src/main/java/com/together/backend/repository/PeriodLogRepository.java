
package com.together.backend.repository;

import com.together.backend.entity.PeriodLog;
import com.together.backend.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PeriodLogRepository
        extends JpaRepository<PeriodLog, Long> {

    List<PeriodLog> findByUserOrderByStartDateDesc(User user);

    Optional<PeriodLog> findByIdAndUser(Long id, User user);

    boolean existsByUserAndStartDate(User user,
                                     java.time.LocalDate startDate);
}