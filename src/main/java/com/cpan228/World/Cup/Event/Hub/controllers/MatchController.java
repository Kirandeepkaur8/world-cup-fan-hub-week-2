package com.cpan228.World.Cup.Event.Hub.controllers;


import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/matches")
public class MatchController {


    private final MatchService matchService;


    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }



    @GetMapping
    public String getMatches(Model model){

        model.addAttribute(
                "matches",
                matchService.getAllMatches()
        );

        return "matches";
    }




    @GetMapping("/create")
    public String showCreateMatchForm(Model model){

        model.addAttribute("match", new Match());

        return "create-match";

    }





    @PostMapping("/create")
    public String createMatch(
            @ModelAttribute("match") Match match){


        matchService.saveMatch(match);


        return "redirect:/matches";

    }





    @GetMapping("/{id}")
    public String getMatch(
            @PathVariable Long id,
            Model model){


        model.addAttribute(
                "match",
                matchService.getMatchById(id)
        );


        return "match-details";

    }


}