package com.umgc.eventapi.repositories;

import com.umgc.eventapi.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Integer> {

    List<Event> findByLocationIgnoreCase(String location);

}