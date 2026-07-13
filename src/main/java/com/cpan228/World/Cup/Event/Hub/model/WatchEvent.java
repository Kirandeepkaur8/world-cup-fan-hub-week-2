package com.cpan228.World.Cup.Event.Hub.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Entity
@Table(name = "WATCH_EVENTS")
public class WatchEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "Title cannot be empty")
    private String title;


    @NotBlank(message = "Venue cannot be empty")
    private String venue;


    @NotNull(message = "Date and time is required")
    @FutureOrPresent(message = "Date must be today or in the future")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime eventTime;


    @NotNull(message = "Capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer capacity;


    @ManyToOne
    @JoinColumn(name = "match_id")
    private Match match;


    public WatchEvent() {
    }


    public WatchEvent(String title, String venue,
                      LocalDateTime eventTime,
                      Integer capacity,
                      Match match) {

        this.title = title;
        this.venue = venue;
        this.eventTime = eventTime;
        this.capacity = capacity;
        this.match = match;
    }


    public Long getId() {
        return id;
    }


    public String getTitle() {
        return title;
    }


    public void setTitle(String title) {
        this.title = title;
    }


    public String getVenue() {
        return venue;
    }


    public void setVenue(String venue) {
        this.venue = venue;
    }


    public LocalDateTime getEventTime() {
        return eventTime;
    }


    public void setEventTime(LocalDateTime eventTime) {
        this.eventTime = eventTime;
    }


    public Integer getCapacity() {
        return capacity;
    }


    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }


    public Match getMatch() {
        return match;
    }


    public void setMatch(Match match) {
        this.match = match;
    }
}