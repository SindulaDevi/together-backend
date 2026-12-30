
package com.together.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.together.backend.entity.SharedTask;
import com.together.backend.entity.SharedTaskProgress;
import com.together.backend.entity.User;

@Repository
public interface SharedTaskProgressRepository
        extends JpaRepository<SharedTaskProgress, Long> {

    List<SharedTaskProgress> findBySharedTask(SharedTask sharedTask);

    Optional<SharedTaskProgress> findBySharedTaskAndUser(
            SharedTask sharedTask, User user);

    List<SharedTaskProgress> findByUser(User user);
}
