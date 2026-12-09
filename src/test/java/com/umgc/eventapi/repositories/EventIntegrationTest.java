package com.umgc.eventapi.repositories;

import com.umgc.eventapi.model.Event;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class EventIntegrationTest {

    @Autowired
    private EventRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void testSaveEventPersistsCorrectly() {
        Event saved = repository.saveAndFlush(
                new Event("Save Test", "Hall A")
        );

        entityManager.clear();

        Event found = repository.findById(
                saved.getId()
        ).orElseThrow();

        assertAll(
                () -> assertNotNull(saved.getId()),
                () -> assertEquals("Save Test", found.getName()),
                () -> assertEquals("Hall A", found.getLocation())
        );
    }

    @Test
    void testFindAllReturnsStoredEvents() {
        repository.save(
                new Event("Integration Event", "Hall B")
        );

        List<Event> events = repository.findAll();

        assertTrue(events.stream().anyMatch(
                event -> "Integration Event".equals(
                        event.getName()
                )
        ));
    }

    @Test
    void testFindByLocationIgnoreCase() {
        repository.save(
                new Event("Event One", "Unit6-Hall-C")
        );

        repository.save(
                new Event("Event Two", "unit6-hall-c")
        );

        List<Event> results =
                repository.findByLocationIgnoreCase(
                        "UNIT6-HALL-C"
                );

        assertEquals(2, results.size());
    }

    @Test
    void testUpdateEventPersistsChanges() {
        Event saved = repository.saveAndFlush(
                new Event("Original Name", "Room A")
        );

        saved.setName("Updated Name");
        repository.saveAndFlush(saved);

        entityManager.clear();

        Event updated = repository.findById(
                saved.getId()
        ).orElseThrow();

        assertEquals("Updated Name", updated.getName());
    }
}