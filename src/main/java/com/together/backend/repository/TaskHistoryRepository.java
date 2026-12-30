
package com.together.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.together.backend.entity.TaskHistory;
import com.together.backend.entity.User;

public interface TaskHistoryRepository
        extends JpaRepository<TaskHistory, Long> {

    List<TaskHistory> findByUserOrderByCompletedAtDesc(User user);
}
