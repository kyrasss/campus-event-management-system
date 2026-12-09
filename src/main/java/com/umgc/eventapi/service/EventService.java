package com.umgc.eventapi.service;

import com.umgc.eventapi.model.Event;
import com.umgc.eventapi.repositories.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    // Get all events
    public List<Event> getAllEvents() {
        return repository.findAll();
    }

    // Get an event by ID
    public Optional<Event> getEventById(Integer id) {
        return repository.findById(id);
    }

    // Create an event
    public Event createEvent(Event event) {
        validate(event);
        checkDuplicate(event, null);
        event.setId(null);
        return repository.save(event);
    }

    // Update an event
    public Optional<Event> updateEvent(Integer id, Event updated) {
        return repository.findById(id).map(existing -> {
            validate(updated);
            checkDuplicate(updated, id);

            existing.setName(updated.getName());
            existing.setLocation(updated.getLocation());

            return repository.save(existing);
        });
    }

    // Delete an event
    public boolean deleteEvent(Integer id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    // Search events by location
    public List<Event> getEventsByLocation(String location) {
        return repository.findByLocationIgnoreCase(location);
    }

    // Validate event data
    private void validate(Event event) {
        if (event == null ||
                event.getName() == null ||
                event.getName().isBlank() ||
                event.getLocation() == null ||
                event.getLocation().isBlank()) {

            throw new IllegalArgumentException("Invalid event data");
        }
    }

    // Check for duplicate events
    private void checkDuplicate(Event event, Integer currentId) {
        boolean duplicate = repository
                .findByLocationIgnoreCase(event.getLocation())
                .stream()
                .anyMatch(existing ->
                        existing.getName()
                                .equalsIgnoreCase(event.getName())
                                && (currentId == null ||
                                !existing.getId().equals(currentId))
                );

        if (duplicate) {
            throw new IllegalArgumentException("Duplicate event");
        }
    }
}