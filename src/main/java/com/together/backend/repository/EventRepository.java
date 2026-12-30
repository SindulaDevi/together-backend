
package com.together.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.together.backend.entity.Event;
import com.together.backend.entity.User;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByUser(User user);

    Optional<Event> findByIdAndUser(Long id, User user);

    void deleteByIdAndUser(Long id, User user);
}
