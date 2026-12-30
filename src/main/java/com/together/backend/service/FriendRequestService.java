
package com.together.backend.service;

import com.together.backend.entity.FriendRequest;

import com.together.backend.entity.FriendRequestStatus;
import com.together.backend.entity.User;
import com.together.backend.repository.FriendRequestRepository;
import com.together.backend.repository.UserRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import com.together.backend.exception.AccessDeniedException;
import com.together.backend.exception.BadRequestException;
import com.together.backend.exception.ConflictException;
import com.together.backend.exception.ResourceNotFoundException;

@Service
public class FriendRequestService {

    private final FriendRequestRepository friendRequestRepository;
    private final UserRepository userRepository;

    public FriendRequestService(
            FriendRequestRepository friendRequestRepository,
            UserRepository userRepository) {

        this.friendRequestRepository = friendRequestRepository;
        this.userRepository = userRepository;
    }

    private User getLoggedInUser() {
        return (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
    }


 @Transactional
 public FriendRequest sendRequest(String receiverEmail) {

    User sender = getLoggedInUser();

    String normalizedEmail = receiverEmail.trim().toLowerCase();

    User receiver = userRepository.findByEmail(normalizedEmail)
            .orElseThrow(() ->
                    new ResourceNotFoundException("User not found"));

    if (sender.getId().equals(receiver.getId())) {
        throw new BadRequestException(
                "You cannot send a friend request to yourself");
    }

    // Check whether a pending request or accepted friendship exists
    boolean alreadyExists =
            friendRequestRepository.existsBySenderAndReceiverAndStatus(
                    sender, receiver, FriendRequestStatus.PENDING)
            ||
            friendRequestRepository.existsBySenderAndReceiverAndStatus(
                    receiver, sender, FriendRequestStatus.PENDING)
            ||
            friendRequestRepository.existsBySenderAndReceiverAndStatus(
                    sender, receiver, FriendRequestStatus.ACCEPTED)
            ||
            friendRequestRepository.existsBySenderAndReceiverAndStatus(
                    receiver, sender, FriendRequestStatus.ACCEPTED);

    if (alreadyExists) {
        throw new ConflictException(
                "A pending request or accepted friendship already exists");
    }

    // A new request can be created after a previous rejection
    FriendRequest request = new FriendRequest();

    request.setSender(sender);
    request.setReceiver(receiver);
    request.setStatus(FriendRequestStatus.PENDING);

    return friendRequestRepository.save(request);
 }

    public List<FriendRequest> getReceivedRequests() {

        User receiver = getLoggedInUser();

        return friendRequestRepository.findByReceiverAndStatus(
                receiver, FriendRequestStatus.PENDING);
    }

    public List<FriendRequest> getSentRequests() {

        User sender = getLoggedInUser();

        return friendRequestRepository.findBySenderAndStatus(
                sender, FriendRequestStatus.PENDING);
    }

    @Transactional
    public FriendRequest respondToRequest(
            Long requestId, FriendRequestStatus status) {

        if (status != FriendRequestStatus.ACCEPTED
                && status != FriendRequestStatus.REJECTED) {
            throw new RuntimeException("Invalid request status");
        }

        User receiver = getLoggedInUser();

        FriendRequest request = friendRequestRepository
        	    .findWithSenderAndReceiverById(requestId)
        	    .orElseThrow(() -> new ResourceNotFoundException("Friend request not found"));

        if (!request.getReceiver().getId().equals(receiver.getId())) {
            throw new AccessDeniedException(
                    "You are not allowed to respond to this request");
        }

        if (request.getStatus() != FriendRequestStatus.PENDING) {
            throw new ConflictException(
                    "This request has already been processed");
        }

        request.setStatus(status);

        return friendRequestRepository.save(request);
    }
}
