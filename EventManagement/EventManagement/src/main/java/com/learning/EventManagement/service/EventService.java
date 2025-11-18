package com.learning.EventManagement.service;

import com.learning.EventManagement.entity.Event;
import com.learning.EventManagement.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public List<Event> getAllEvents(){
        return eventRepository.findAll();
    }
}
