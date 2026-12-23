package com.rishabh.tickets.services;

import com.rishabh.tickets.domain.CreateEventRequest;
import com.rishabh.tickets.domain.entities.Event;

import java.util.UUID;

public interface EventService  {
    Event createEvent(UUID organizerId, CreateEventRequest event);
}
