package com.cpan228.World.Cup.Event.Hub.service;


import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.repository.WatchEventRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class WatchEventService {


    private final WatchEventRepository watchEventRepository;


    public WatchEventService(WatchEventRepository watchEventRepository) {
        this.watchEventRepository = watchEventRepository;
    }


    public List<WatchEvent> getWatchEvents() {

        List<WatchEvent> events = new ArrayList<>();

        watchEventRepository.findAll()
                .forEach(events::add);

        return events;
    }


    public void addWatchEvent(WatchEvent event) {

        watchEventRepository.save(event);

    }

}