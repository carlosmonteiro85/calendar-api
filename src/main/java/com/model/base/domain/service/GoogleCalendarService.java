package com.model.base.domain.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import com.google.api.client.util.DateTime;
import com.google.api.services.calendar.Calendar; 
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.EventDateTime;
import com.google.api.services.calendar.model.Events;

@Service
@RequiredArgsConstructor
public class GoogleCalendarService {
  
    private final Calendar googleCalendarClient;

    public List<Event> listEvents() throws IOException {
        Events events = googleCalendarClient.events().list("85devs@gmail.com")
            .setMaxResults(10)
            .setOrderBy("startTime")
            .setSingleEvents(true)
            .execute();
        return events.getItems();
    }

    public Event createEvent(String summary, String location, LocalDateTime start, LocalDateTime end) throws IOException {
        Event event = new Event()
            .setSummary(summary)
            .setLocation(location);

        DateTime startDateTime = new DateTime(start.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        event.setStart(new EventDateTime().setDateTime(startDateTime));

        DateTime endDateTime = new DateTime(end.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        event.setEnd(new EventDateTime().setDateTime(endDateTime));

        return googleCalendarClient.events().insert("primary", event).execute();
    }

    public Event getEvent(String eventId) throws IOException {
        return googleCalendarClient.events().get("primary", eventId).execute();
    }

    public Event updateEvent(String eventId, String newSummary) throws IOException {
        Event event = googleCalendarClient.events().get("primary", eventId).execute();
        event.setSummary(newSummary);
        return googleCalendarClient.events().update("primary", eventId, event).execute();
    }

    public com.google.api.services.calendar.model.Calendar createCalendar(String summary) throws IOException {
        com.google.api.services.calendar.model.Calendar entry = new com.google.api.services.calendar.model.Calendar();
        entry.setSummary(summary);
        return googleCalendarClient.calendars().insert(entry).execute();
    }
}