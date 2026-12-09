package com.umgc.eventapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // Test 1: GET all events returns 200
    @Test
    void testGetAllEventsReturns200() throws Exception {
        mockMvc.perform(get("/api/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    // Test 2: Valid POST returns 201
    @Test
    void testCreateValidEventReturns201() throws Exception {
        String json = """
            {
                "name": "MockMvc Event",
                "location": "Room Z"
            }
            """;

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name")
                        .value("MockMvc Event"))
                .andExpect(jsonPath("$.location")
                        .value("Room Z"));
    }

    // Test 3: Invalid POST returns 400
    @Test
    void testCreateInvalidEventReturns400() throws Exception {
        String json = """
            {
                "name": "",
                "location": ""
            }
            """;

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }

    // Test 4: Duplicate event returns 400
    @Test
    void testCreateDuplicateEventReturns400() throws Exception {
        String json = """
            {
                "name": "Duplicate Event",
                "location": "Hall D"
            }
            """;

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }

    // Test 5: Missing event returns 404
    @Test
    void testGetMissingEventReturns404() throws Exception {
        mockMvc.perform(get("/api/events/99999999"))
                .andExpect(status().isNotFound());
    }
}
