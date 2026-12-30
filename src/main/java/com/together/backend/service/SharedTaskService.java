
package com.together.backend.service;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.together.backend.entity.TaskHistory;
import com.together.backend.repository.TaskHistoryRepository;
import com.together.backend.dto.SharedTaskRequest;
import com.together.backend.dto.SharedTaskResponse;
import com.together.backend.entity.FriendRequest;
import com.together.backend.entity.FriendRequestStatus;
import com.together.backend.entity.SharedTask;
import com.together.backend.entity.SharedTaskProgress;
import com.together.backend.entity.User;
import com.together.backend.repository.FriendRepository;
import com.together.backend.repository.SharedTaskProgressRepository;
import com.together.backend.repository.SharedTaskRepository;

@Service
public class SharedTaskService {

    private final SharedTaskRepository sharedTaskRepository;
    private final SharedTaskProgressRepository progressRepository;
    private final FriendRepository friendRepository;
    private final TaskHistoryRepository taskHistoryRepository;
    
    public SharedTaskService(
            SharedTaskRepository sharedTaskRepository,
            SharedTaskProgressRepository progressRepository,
            FriendRepository friendRepository,
            TaskHistoryRepository taskHistoryRepository) {

        this.sharedTaskRepository = sharedTaskRepository;
        this.progressRepository = progressRepository;
        this.friendRepository = friendRepository;
        this.taskHistoryRepository = taskHistoryRepository;
    }

    private User getLoggedInUser() {
        return (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
    }

    private User getAcceptedFriend(Long friendId, User user) {

        List<FriendRequest> friendships =
                friendRepository.findBySenderAndStatusOrReceiverAndStatus(
                        user, FriendRequestStatus.ACCEPTED,
                        user, FriendRequestStatus.ACCEPTED);

        return friendships.stream()
                .filter(request ->
                        request.getSender().getId().equals(user.getId())
                                && request.getReceiver().getId().equals(friendId)
                        ||
                        request.getReceiver().getId().equals(user.getId())
                                && request.getSender().getId().equals(friendId))
                .map(request ->
                        request.getSender().getId().equals(user.getId())
                                ? request.getReceiver()
                                : request.getSender())
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "You can share tasks only with accepted friends."));
    }

    @Transactional
    public SharedTaskResponse createSharedTask(SharedTaskRequest request) {

        User user = getLoggedInUser();

        if (request.getFriendId() == null) {
            throw new IllegalArgumentException("Please select a friend.");
        }

        User friend = getAcceptedFriend(request.getFriendId(), user);

        SharedTask task = new SharedTask();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCategory(request.getCategory());
        task.setDueDate(request.getDueDate());
        task.setCreatedBy(user);
        task.setFriend(friend);

        sharedTaskRepository.save(task);

        SharedTaskProgress myProgress = new SharedTaskProgress();
        myProgress.setSharedTask(task);
        myProgress.setUser(user);

        SharedTaskProgress friendProgress = new SharedTaskProgress();
        friendProgress.setSharedTask(task);
        friendProgress.setUser(friend);

        progressRepository.save(myProgress);
        progressRepository.save(friendProgress);

        return buildResponse(task, user);
    }

    @Transactional(readOnly = true)
    public List<SharedTaskResponse> getMySharedTasks() {

        User user = getLoggedInUser();

        return sharedTaskRepository
                .findByCreatedByOrFriend(user, user)
                .stream()
                .filter(task -> {
                    Long otherId = task.getCreatedBy().getId().equals(user.getId())
                            ? task.getFriend().getId()
                            : task.getCreatedBy().getId();

                    try {
                        getAcceptedFriend(otherId, user);
                        return true;
                    } catch (IllegalArgumentException exception) {
                        return false;
                    }
                })
                .map(task -> buildResponse(task, user))
                .toList();
    }


 @Transactional
 public SharedTaskResponse updateMyProgress(Long taskId, boolean completed) {

    User user = getLoggedInUser();

    SharedTask task = sharedTaskRepository
            .findByIdAndCreatedByOrIdAndFriend(
                    taskId, user, taskId, user)
            .orElseThrow(() ->
                    new IllegalArgumentException("Shared task not found."));

    Long otherId = task.getCreatedBy().getId().equals(user.getId())
            ? task.getFriend().getId()
            : task.getCreatedBy().getId();

    getAcceptedFriend(otherId, user);

    SharedTaskProgress myProgress = progressRepository
            .findBySharedTaskAndUser(task, user)
            .orElseThrow(() ->
                    new IllegalArgumentException("Your progress record was not found."));

    // Record history only when the user's progress changes to completed
    if (completed && !myProgress.isCompleted()) {

        TaskHistory history = new TaskHistory();

        history.setTaskTitle(task.getTitle());
        history.setCategory(task.getCategory());
        history.setActivityType("SHARED");

        history.setUser(user);

        taskHistoryRepository.save(history);
    }

    myProgress.setCompleted(completed);
    progressRepository.save(myProgress);

    return buildResponse(task, user);
 }


    private SharedTaskResponse buildResponse(SharedTask task, User user) {

        User otherUser = task.getCreatedBy().getId().equals(user.getId())
                ? task.getFriend()
                : task.getCreatedBy();

        List<SharedTaskProgress> progressRecords =
                progressRepository.findBySharedTask(task);

        SharedTaskProgress myProgress = progressRecords.stream()
                .filter(progress ->
                        progress.getUser().getId().equals(user.getId()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Your progress record was not found."));

        SharedTaskProgress otherProgress = progressRecords.stream()
                .filter(progress ->
                        progress.getUser().getId().equals(otherUser.getId()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Friend progress record was not found."));

        SharedTaskResponse response = new SharedTaskResponse();

        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setCategory(task.getCategory());
        response.setDueDate(task.getDueDate());
        response.setCreatedAt(task.getCreatedAt());

        response.setCreatedById(task.getCreatedBy().getId());
        response.setCreatedByName(task.getCreatedBy().getName());

        response.setFriendId(task.getFriend().getId());
        response.setFriendName(task.getFriend().getName());

        response.setMyCompleted(myProgress.isCompleted());
        response.setFriendCompleted(otherProgress.isCompleted());
        response.setCompleted(
                myProgress.isCompleted() && otherProgress.isCompleted());

        return response;
    }
}