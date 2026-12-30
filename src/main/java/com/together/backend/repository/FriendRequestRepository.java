
package com.together.backend.repository;

import com.together.backend.entity.FriendRequest;
import com.together.backend.entity.User;
import com.together.backend.entity.FriendRequestStatus;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FriendRequestRepository
        extends JpaRepository<FriendRequest, Long> {

    // Find requests received by a user
    @EntityGraph(attributePaths = {"sender", "receiver"})
    List<FriendRequest> findByReceiverAndStatus(
            User receiver, FriendRequestStatus status);

    // Find requests sent by a user
    @EntityGraph(attributePaths = {"sender", "receiver"})
    List<FriendRequest> findBySenderAndStatus(
            User sender, FriendRequestStatus status);
    
    @EntityGraph(attributePaths = {"sender", "receiver"})
    Optional<FriendRequest> findWithSenderAndReceiverById(Long id);

    // Check whether a request already exists with a particular status
    boolean existsBySenderAndReceiverAndStatus(
            User sender, User receiver, FriendRequestStatus status);

    // Check whether a request exists in either direction
    boolean existsBySenderAndReceiver(
            User sender, User receiver);
}
