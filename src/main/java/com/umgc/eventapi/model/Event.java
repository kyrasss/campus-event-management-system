package com.umgc.eventapi.model;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;


@Entity
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Name must not be empty")
    private String name;

    @NotBlank(message = "Location must not be empty")
    private String location;


    // Required by JPA
    public Event() {
    }

    // Constructor for new database events
    public Event(String name, String location) {
        this.name = name;
        this.location = location;
    }

    // Keeps compatibility with your Unit 2 code
    public Event(int id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}