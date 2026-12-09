package com.umgc.eventapi.controller;

import com.umgc.eventapi.model.Event;
import com.umgc.eventapi.service.EventService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EventViewController {

    private final EventService service;

    public EventViewController(EventService service) {
        this.service = service;
    }

    @GetMapping("/events/view")
    public String viewEvents(Model model) {
        model.addAttribute("events", service.getAllEvents());
        return "events";
    }

    @PostMapping("/events/add")
    public String addEvent(
            @RequestParam String name,
            @RequestParam String location,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {
            service.createEvent(new Event(name, location));

            redirectAttributes.addFlashAttribute(
                    "success", "Event added successfully.");

            return "redirect:/events/view";

        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("events", service.getAllEvents());
            return "events";
        }
    }

    @PostMapping("/events/delete/{id}")
    public String deleteEvent(
            @PathVariable Integer id,
            RedirectAttributes redirectAttributes) {

        service.deleteEvent(id);

        redirectAttributes.addFlashAttribute(
                "success", "Event deleted successfully.");

        return "redirect:/events/view";
    }
}