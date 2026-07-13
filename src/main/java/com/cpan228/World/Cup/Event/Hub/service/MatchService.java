package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.repository.MatchRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MatchService {

    private final MatchRepository matchRepository;

    public MatchService(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;

        createInitialMatches();
    }

    private void createInitialMatches() {

        if (matchRepository.count() == 0) {

            matchRepository.save(
                    new Match(
                            null,
                            "Canada",
                            "Brazil",
                            LocalDateTime.now().plusDays(5),
                            "Scheduled",
                            0,
                            0
                    )
            );

            matchRepository.save(
                    new Match(
                            null,
                            "Argentina",
                            "France",
                            LocalDateTime.now().plusDays(10),
                            "Scheduled",
                            0,
                            0
                    )
            );

            matchRepository.save(
                    new Match(
                            null,
                            "Germany",
                            "Spain",
                            LocalDateTime.now().plusDays(15),
                            "Scheduled",
                            0,
                            0
                    )
            );
        }
    }

    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    public Match getMatchById(Long id) {
        return matchRepository.findById(id).orElse(null);
    }

    public void saveMatch(Match match) {

        if (match.getStatus() == null || match.getStatus().isBlank()) {
            match.setStatus("Scheduled");
        }

        match.setHomeScore(0);
        match.setAwayScore(0);

        matchRepository.save(match);
    }
}