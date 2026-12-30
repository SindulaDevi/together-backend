
package com.together.backend.repository;

import java.util.List;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.together.backend.entity.Task;
import com.together.backend.entity.User;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Get all tasks belonging to a particular user
    List<Task> findByUser(User user);
    
    Optional<Task> findByIdAndUser(Long id, User user);
    
    

}
