package com.umgc.eventapi.service;

import com.umgc.eventapi.model.Event;
import com.umgc.eventapi.repositories.EventRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class EventServiceTest {

    @Autowired
    private EventService service;

    @Autowired
    private EventRepository repository;

    @Test
    void testCreateEvent() {
        Event event = new Event("Test Workshop", "Room A");

        Event saved = service.createEvent(event);

        assertNotNull(saved.getId());
        assertEquals("Test Workshop", saved.getName());
        assertEquals("Room A", saved.getLocation());
    }

    @Test
    void testCreateEventWithInvalidData() {
        Event event = new Event("", "");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.createEvent(event)
        );

        assertEquals("Invalid event data", exception.getMessage());
    }

    @Test
    void testDuplicateEvent() {
        service.createEvent(
                new Event("Duplicate Workshop", "Room B")
        );

        Event duplicate = new Event(
                "Duplicate Workshop", "Room B"
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.createEvent(duplicate)
        );

        assertEquals("Duplicate event", exception.getMessage());
    }

    @Test
    void testDeleteEvent() {
        Event saved = service.createEvent(
                new Event("Delete Test", "Room C")
        );

        Integer id = saved.getId();

        assertTrue(repository.existsById(id));
        assertTrue(service.deleteEvent(id));
        assertFalse(repository.existsById(id));
    }
}