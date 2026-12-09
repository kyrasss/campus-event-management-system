package com.umgc.eventapi;

import com.umgc.eventapi.model.Event;
import com.umgc.eventapi.repositories.EventRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class EventRepositoryTest {

    @Autowired
    private EventRepository repository;

    @Test
    void testSave() {
        Event event = new Event("Test Event", "Room A");

        Event saved = repository.save(event);

        assertNotNull(saved.getId());
    }
}
