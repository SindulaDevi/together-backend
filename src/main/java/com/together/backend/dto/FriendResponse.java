
package com.together.backend.dto;

import com.together.backend.entity.FriendRequest;
import com.together.backend.entity.User;

public class FriendResponse {

    private Long id;
    private String name;
    private String email;

    public FriendResponse(FriendRequest request, Long loggedInUserId) {

        User friend;

        if (request.getSender().getId().equals(loggedInUserId)) {
            friend = request.getReceiver();
        } else {
            friend = request.getSender();
        }

        this.id = friend.getId();
        this.name = friend.getName();
        this.email = friend.getEmail();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}