
package com.together.backend.service;

import java.util.List;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.together.backend.dto.EventRequest;
import com.together.backend.dto.EventResponse;
import com.together.backend.entity.Event;
import com.together.backend.entity.User;
import com.together.backend.repository.EventRepository;

import com.together.backend.exception.ResourceNotFoundException;

@Service
@Transactional
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    private User getLoggedInUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return (User) authentication.getPrincipal();
    }

    public EventResponse createEvent(EventRequest request) {

        User user = getLoggedInUser();

        Event event = new Event();
        event.setTitle(request.getTitle());
        event.setTarget(request.getTarget());
        event.setUser(user);

        Event savedEvent = eventRepository.save(event);

        return convertToResponse(savedEvent);
    }

    @Transactional(readOnly = true)
    public List<EventResponse> getMyEvents() {

        User user = getLoggedInUser();

        return eventRepository.findByUser(user)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public EventResponse updateEvent(Long eventId, EventRequest request) {

        User user = getLoggedInUser();

        Event event = eventRepository.findByIdAndUser(eventId, user)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Event not found"));

        event.setTitle(request.getTitle());
        event.setTarget(request.getTarget());

        Event updatedEvent = eventRepository.save(event);

        return convertToResponse(updatedEvent);
    }

    public void deleteEvent(Long eventId) {

        User user = getLoggedInUser();

        Event event = eventRepository.findByIdAndUser(eventId, user)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Event not found"));

        eventRepository.delete(event);
    }

    private EventResponse convertToResponse(Event event) {

        return new EventResponse(
                event.getId(),
                event.getTitle(),
                event.getTarget(),
                event.getCreatedAt()
        );
    }
}
