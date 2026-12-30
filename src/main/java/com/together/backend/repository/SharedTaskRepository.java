
package com.together.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.together.backend.entity.SharedTask;
import com.together.backend.entity.User;

@Repository
public interface SharedTaskRepository
        extends JpaRepository<SharedTask, Long> {

    List<SharedTask> findByCreatedByOrFriend(
            User createdBy, User friend);

    Optional<SharedTask> findByIdAndCreatedByOrIdAndFriend(
            Long id1, User createdBy,
            Long id2, User friend);
}
