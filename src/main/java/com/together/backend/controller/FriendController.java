
package com.together.backend.controller;

import com.together.backend.dto.FriendResponse;
import com.together.backend.entity.FriendRequest;
import com.together.backend.entity.User;
import com.together.backend.service.FriendService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/friends")
public class FriendController {

    private final FriendService friendService;

    public FriendController(FriendService friendService) {
        this.friendService = friendService;
    }

    @GetMapping
    public List<FriendResponse> getMyFriends() {

        User loggedInUser = (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        List<FriendRequest> friends = friendService.getMyFriends();

        return friends.stream()
                .map(request -> new FriendResponse(
                        request, loggedInUser.getId()))
                .toList();
    }
    
    @DeleteMapping("/{friendId}")
    public void removeFriend(@PathVariable Long friendId) {
        friendService.removeFriend(friendId);
    }
}
