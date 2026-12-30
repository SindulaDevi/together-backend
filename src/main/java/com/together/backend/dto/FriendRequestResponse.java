
package com.together.backend.dto;

import java.time.LocalDateTime;

import com.together.backend.entity.FriendRequest;
import com.together.backend.entity.FriendRequestStatus;

public class FriendRequestResponse {

    private Long id;
    private Long senderId;
    private String senderName;
    private Long receiverId;
    private String receiverName;
    private FriendRequestStatus status;
    private LocalDateTime createdAt;

    public FriendRequestResponse() {
    }

    public FriendRequestResponse(FriendRequest request) {
        this.id = request.getId();

        this.senderId = request.getSender().getId();
        this.senderName = request.getSender().getName();

        this.receiverId = request.getReceiver().getId();
        this.receiverName = request.getReceiver().getName();

        this.status = request.getStatus();
        this.createdAt = request.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getSenderId() {
        return senderId;
    }

    public String getSenderName() {
        return senderName;
    }

    public Long getReceiverId() {
        return receiverId;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public FriendRequestStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
