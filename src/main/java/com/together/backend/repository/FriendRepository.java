
package com.together.backend.repository;

import com.together.backend.entity.FriendRequest;
import com.together.backend.entity.FriendRequestStatus;
import com.together.backend.entity.User;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FriendRepository extends JpaRepository<FriendRequest, Long> {

    @EntityGraph(attributePaths = {"sender", "receiver"})
    List<FriendRequest> findBySenderAndStatusOrReceiverAndStatus(
            User sender,
            FriendRequestStatus senderStatus,
            User receiver,
            FriendRequestStatus receiverStatus
    );
    
    void deleteBySenderAndReceiverAndStatus(
    	    User sender,
    	    User receiver,
    	    FriendRequestStatus status
    	);
}
