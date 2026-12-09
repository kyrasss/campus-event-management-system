package com.umgc.eventapi.controller;

import com.umgc.eventapi.model.Event;
import com.umgc.eventapi.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    // Get all events
    @GetMapping
    public List<Event> getAllEvents() {
        return service.getAllEvents();
    }

    // Get an event by ID
    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(
            @PathVariable Integer id) {

        return service.getEventById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create an event
    @PostMapping
    public ResponseEntity<Event> createEvent(
            @Valid @RequestBody Event event) {

        return ResponseEntity.status(201)
                .body(service.createEvent(event));
    }

    // Update an event
    @PutMapping("/{id}")
    public ResponseEntity<Event> updateEvent(
            @PathVariable Integer id,
            @Valid @RequestBody Event updated) {

        return service.updateEvent(id, updated)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete an event
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(
            @PathVariable Integer id) {

        if (service.deleteEvent(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // Search events by location
    @GetMapping("/location/{location}")
    public List<Event> getEventsByLocation(
            @PathVariable String location) {

        return service.getEventsByLocation(location);
    }
}

