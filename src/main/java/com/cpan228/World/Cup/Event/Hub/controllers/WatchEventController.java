package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.repository.WatchEventRepository;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;

@Controller
public class WatchEventController {

    private final WatchEventService watchEventService;
    private final MatchService matchService;
    private final WatchEventRepository watchEventRepository;

    /*
     * These are the only WatchEvent fields that users
     * are allowed to use for sorting.
     */
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
            "id",
            "title",
            "venue",
            "capacity",
            "eventTime"
    );

    public WatchEventController(
            WatchEventService watchEventService,
            MatchService matchService,
            WatchEventRepository watchEventRepository) {

        this.watchEventService = watchEventService;
        this.matchService = matchService;
        this.watchEventRepository = watchEventRepository;
    }

    /*
     * Displays watch events with pagination,
     * sorting, searching and filtering.
     */
    @GetMapping("/events")
    public String showEvents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "ASC") String direction,
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(defaultValue = "all") String filterType,
            Model model) {

        /*
         * Do not allow negative page numbers.
         */
        int safePage = Math.max(page, 0);

        /*
         * Page size must be at least 1.
         * A maximum of 100 prevents extremely large requests.
         */
        int safeSize = Math.min(
                Math.max(size, 1),
                100
        );

        /*
         * Use id when an invalid sorting property is supplied.
         */
        String safeSort = ALLOWED_SORT_FIELDS.contains(sort)
                ? sort
                : "id";

        /*
         * Use descending order only when DESC was requested.
         * Otherwise, use ascending order.
         */
        Sort.Direction sortDirection =
                "DESC".equalsIgnoreCase(direction)
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        /*
         * Create the Spring Data pagination and sorting request.
         */
        Pageable pageable = PageRequest.of(
                safePage,
                safeSize,
                Sort.by(sortDirection, safeSort)
        );

        /*
         * Remove spaces before and after the search input.
         */
        String cleanSearch = search == null
                ? ""
                : search.trim();

        Page<WatchEvent> eventPage;

        /*
         * Select the correct repository method based
         * on the filter selected by the user.
         */
        switch (filterType) {

            case "title":

                eventPage =
                        watchEventRepository
                                .findByTitleContainingIgnoreCase(
                                        cleanSearch,
                                        pageable
                                );

                break;

            case "capacity":

                int capacity;

                try {
                    capacity = Integer.parseInt(cleanSearch);
                } catch (NumberFormatException exception) {
                    capacity = 0;
                }

                eventPage =
                        watchEventRepository
                                .findByCapacityGreaterThan(
                                        capacity,
                                        pageable
                                );

                break;

            case "largest":

                eventPage =
                        watchEventRepository
                                .findLargestEvents(pageable);

                break;

            case "venueCapacity":

                /*
                 * The assignment permits a fixed minimum
                 * capacity such as 10 or 20.
                 */
                int minimumCapacity = 20;

                eventPage =
                        watchEventRepository
                                .findEventsByVenueAndCapacity(
                                        cleanSearch,
                                        minimumCapacity,
                                        pageable
                                );

                break;

            case "all":
            default:

                /*
                 * Reset invalid filter values to all.
                 */
                filterType = "all";

                eventPage =
                        watchEventRepository
                                .findAll(pageable);

                break;
        }

        /*
         * Creates page indexes such as 0, 1 and 2.
         * Thymeleaf will display them as pages 1, 2 and 3.
         */
        List<Integer> pageNumbers =
                IntStream.range(
                                0,
                                eventPage.getTotalPages()
                        )
                        .boxed()
                        .toList();

        /*
         * Records displayed on the current page.
         */
        model.addAttribute(
                "events",
                eventPage.getContent()
        );

        /*
         * Pagination attributes required by events.html.
         */
        model.addAttribute(
                "totalPages",
                eventPage.getTotalPages()
        );

        model.addAttribute(
                "totalElements",
                eventPage.getTotalElements()
        );

        model.addAttribute(
                "currentPage",
                eventPage.getNumber()
        );

        model.addAttribute(
                "pageSize",
                eventPage.getSize()
        );

        model.addAttribute(
                "hasPrevious",
                eventPage.hasPrevious()
        );

        model.addAttribute(
                "hasNext",
                eventPage.hasNext()
        );

        model.addAttribute(
                "pageNumbers",
                pageNumbers
        );

        /*
         * Preserve the selected search and sorting values.
         */
        model.addAttribute(
                "search",
                cleanSearch
        );

        model.addAttribute(
                "sort",
                safeSort
        );

        model.addAttribute(
                "direction",
                sortDirection.name()
        );

        model.addAttribute(
                "filterType",
                filterType
        );

        return "events";
    }

    /*
     * Displays the watch-event creation form.
     */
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

    /*
     * Validates and saves a new watch event.
     */
    @PostMapping("/create-event")
    public String createEvent(
            @Valid
            @ModelAttribute("watchEvent")
            WatchEvent watchEvent,
            BindingResult result,
            Model model) {

        /*
         * Confirm that the user selected a match.
         */
        if (watchEvent.getMatch() == null ||
                watchEvent.getMatch().getId() == null) {

            result.rejectValue(
                    "match",
                    "match.required",
                    "Please select a match"
            );
        }

        /*
         * Return to the form when validation fails.
         */
        if (result.hasErrors()) {

            model.addAttribute(
                    "matches",
                    matchService.getAllMatches()
            );

            return "create-event";
        }

        Long selectedMatchId =
                watchEvent.getMatch().getId();

        Match selectedMatch =
                matchService.getMatchById(
                        selectedMatchId
                );

        /*
         * Confirm that the selected match exists.
         */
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

        watchEventService.addWatchEvent(
                watchEvent
        );

        return "redirect:/events";
    }
}