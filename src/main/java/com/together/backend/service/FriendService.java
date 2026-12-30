
package com.together.backend.service;

import com.together.backend.entity.FriendRequest;

import com.together.backend.entity.FriendRequestStatus;
import com.together.backend.entity.User;
import com.together.backend.repository.FriendRepository;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

import com.together.backend.exception.ResourceNotFoundException;

@Service
public class FriendService {

	private final FriendRepository friendRepository;

	public FriendService(FriendRepository friendRepository) {
		this.friendRepository = friendRepository;
	}

	private User getLoggedInUser() {
		return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	}

	public List<FriendRequest> getMyFriends() {

		User user = getLoggedInUser();

		return friendRepository.findBySenderAndStatusOrReceiverAndStatus(user, FriendRequestStatus.ACCEPTED, user,
				FriendRequestStatus.ACCEPTED);
	}

	@Transactional
	public void removeFriend(Long friendId) {

		User user = getLoggedInUser();

		List<FriendRequest> friendships = friendRepository.findBySenderAndStatusOrReceiverAndStatus(user,
				FriendRequestStatus.ACCEPTED, user, FriendRequestStatus.ACCEPTED);

		FriendRequest friendship = friendships.stream()
				.filter(request -> (request.getSender().getId().equals(user.getId())
						&& request.getReceiver().getId().equals(friendId))
						|| (request.getReceiver().getId().equals(user.getId())
								&& request.getSender().getId().equals(friendId)))
				.findFirst()
				.orElseThrow(() -> new ResourceNotFoundException("Friendship not found"));

		friendRepository.delete(friendship);
	}
}
