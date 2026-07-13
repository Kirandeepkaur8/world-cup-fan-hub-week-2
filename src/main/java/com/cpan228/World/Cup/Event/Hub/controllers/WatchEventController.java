package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WatchEventController {

    private final WatchEventService watchEventService;
    private final MatchService matchService;

    public WatchEventController(
            WatchEventService watchEventService,
            MatchService matchService) {

        this.watchEventService = watchEventService;
        this.matchService = matchService;
    }

    @GetMapping("/events")
    public String showEvents(Model model) {

        model.addAttribute(
                "events",
                watchEventService.getWatchEvents()
        );

        return "events";
    }

    @GetMapping("/create-event")
    public String createEventForm(Model model) {

        model.addAttribute(
                "watchEvent",
                new WatchEvent()
        );

        model.addAttribute(
                "matches",
                matchService.getAllMatches()
        );

        return "create-event";
    }

    @PostMapping("/create-event")
    public String createEvent(
            @Valid @ModelAttribute("watchEvent") WatchEvent watchEvent,
            BindingResult result,
            Model model) {

        if (watchEvent.getMatch() == null ||
                watchEvent.getMatch().getId() == null) {

            result.rejectValue(
                    "match",
                    "match.required",
                    "Please select a match"
            );
        }

        if (result.hasErrors()) {

            model.addAttribute(
                    "matches",
                    matchService.getAllMatches()
            );

            return "create-event";
        }

        Long selectedMatchId = watchEvent.getMatch().getId();

        Match selectedMatch =
                matchService.getMatchById(selectedMatchId);

        if (selectedMatch == null) {

            result.rejectValue(
                    "match",
                    "match.invalid",
                    "The selected match could not be found"
            );

            model.addAttribute(
                    "matches",
                    matchService.getAllMatches()
            );

            return "create-event";
        }

        watchEvent.setMatch(selectedMatch);

        watchEventService.addWatchEvent(watchEvent);

        return "redirect:/events";
    }
}