
package com.together.backend.controller;

import com.together.backend.dto.FriendRequestResponse;
import com.together.backend.dto.FriendRequestSendRequest;
import com.together.backend.entity.FriendRequest;
import com.together.backend.entity.FriendRequestStatus;
import com.together.backend.service.FriendRequestService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/friends")
public class FriendRequestController {

    private final FriendRequestService friendRequestService;

    public FriendRequestController(
            FriendRequestService friendRequestService) {
        this.friendRequestService = friendRequestService;
    }

    // Send a friend request
    @PostMapping("/requests")
    public ResponseEntity<FriendRequestResponse> sendRequest(
            @Valid @RequestBody FriendRequestSendRequest request) {

        FriendRequest result =
                friendRequestService.sendRequest(
                        request.getReceiverEmail());

        return ResponseEntity.ok(
                new FriendRequestResponse(result));
    }

    // View received friend requests
    @GetMapping("/requests/received")
    public ResponseEntity<List<FriendRequestResponse>>
            getReceivedRequests() {

        List<FriendRequestResponse> requests =
                friendRequestService.getReceivedRequests()
                        .stream()
                        .map(FriendRequestResponse::new)
                        .toList();

        return ResponseEntity.ok(requests);
    }

    // View sent friend requests
    @GetMapping("/requests/sent")
    public ResponseEntity<List<FriendRequestResponse>>
            getSentRequests() {

        List<FriendRequestResponse> requests =
                friendRequestService.getSentRequests()
                        .stream()
                        .map(FriendRequestResponse::new)
                        .toList();

        return ResponseEntity.ok(requests);
    }

    // Accept a friend request
    @PatchMapping("/requests/{requestId}/accept")
    public ResponseEntity<FriendRequestResponse> acceptRequest(
            @PathVariable Long requestId) {

        FriendRequest result =
                friendRequestService.respondToRequest(
                        requestId, FriendRequestStatus.ACCEPTED);

        return ResponseEntity.ok(
                new FriendRequestResponse(result));
    }

    // Reject a friend request
    @PatchMapping("/requests/{requestId}/reject")
    public ResponseEntity<FriendRequestResponse> rejectRequest(
            @PathVariable Long requestId) {

        FriendRequest result =
                friendRequestService.respondToRequest(
                        requestId, FriendRequestStatus.REJECTED);

        return ResponseEntity.ok(
                new FriendRequestResponse(result));
    }
}
