package com.model.base.api.controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.api.services.calendar.model.Event;      // O compromisso individual
import com.model.base.domain.service.GoogleCalendarService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/calendario")
public class CalendarController {

    private final GoogleCalendarService calendarService;

    @GetMapping("/eventos")
    public ResponseEntity<List<Event>> listar() throws IOException {
        return ResponseEntity.ok(calendarService.listEvents());
    }

    @PostMapping("/eventos")
    public ResponseEntity<Event> criar(@RequestBody EventRequest request) throws IOException {
        Event novo = calendarService.createEvent(
            request.summary(), 
            request.location(), 
            request.start(), 
            request.end()
        );
        return ResponseEntity.ok(novo);
    }

    @GetMapping("/eventos/{id}")
    public ResponseEntity<Event> detalhar(@PathVariable String id) throws IOException {
        return ResponseEntity.ok(calendarService.getEvent(id));
    }

    @PutMapping("/eventos/{id}")
    public ResponseEntity<Event> editar(@PathVariable String id, @RequestBody String novoTitulo) throws IOException {
        return ResponseEntity.ok(calendarService.updateEvent(id, novoTitulo));
    }
}

record EventRequest(String summary, String location, LocalDateTime start, LocalDateTime end) {}
