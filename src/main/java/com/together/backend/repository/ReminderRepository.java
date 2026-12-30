
package com.together.backend.repository;

import com.together.backend.entity.Reminder;
import com.together.backend.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ReminderRepository extends JpaRepository<Reminder, Long> {

    List<Reminder> findByUserOrderByReminderTimeAsc(User user);

    Optional<Reminder> findByIdAndUser(Long id, User user);

    void deleteByIdAndUser(Long id, User user);
}
