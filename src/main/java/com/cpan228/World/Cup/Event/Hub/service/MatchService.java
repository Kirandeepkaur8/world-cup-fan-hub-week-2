package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.Team;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Getter
public class MatchService {

    private List<Match> matchList = new ArrayList<>();
    private long matchId = 1;

    public MatchService(TeamService teamService) {

        Match match1 = new Match();
        match1.setHomeTeam(teamService.getTeamById(1L));
        match1.setAwayTeam(teamService.getTeamById(2L));
        match1.setMatchTime(LocalDateTime.of(2026, 6, 11, 18, 0));
        addMatch(match1);

        Match match2 = new Match();
        match2.setHomeTeam(teamService.getTeamById(3L));
        match2.setAwayTeam(teamService.getTeamById(4L));
        match2.setMatchTime(LocalDateTime.of(2026, 6, 12, 20, 0));
        addMatch(match2);

        Match match3 = new Match();
        match3.setHomeTeam(teamService.getTeamById(5L));
        match3.setAwayTeam(teamService.getTeamById(6L));
        match3.setMatchTime(LocalDateTime.of(2026, 6, 13, 15, 0));
        addMatch(match3);
    }

    public void addMatch(Match match) {
        match.setId(matchId++);

        if (match.getStatus() == null || match.getStatus().isEmpty()) {
            match.setStatus("SCHEDULED");
        }

        matchList.add(match);
    }

    public Match getMatchById(Long id) {
        return matchList.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}