package com.learning.EventManagement.controller;

import com.learning.EventManagement.entity.Event;
import com.learning.EventManagement.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v0/event")
public class EventController {

    @Autowired
    private EventRepository eventRepository;

    @GetMapping
    public ResponseEntity<List<Event>> getAllEvents(){
        return ResponseEntity.accepted().body(eventRepository.findAll());
    }

    @GetMapping("/{Id}")
    public Long getEventById(@PathVariable Long Id){
        return Id;
    }

    @PostMapping
    public ResponseEntity<Event> addEvent(@RequestBody Event event){
        return ResponseEntity.accepted().body(eventRepository.save(event));
    }


}
