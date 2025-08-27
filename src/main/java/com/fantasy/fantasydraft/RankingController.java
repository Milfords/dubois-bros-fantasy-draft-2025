package com.fantasy.fantasydraft;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RankingController {

    private final RankingService rankingService;

    // Constructor injection
    public RankingController(RankingService rankingService) {
        this.rankingService = rankingService;
    }

    // ✅ NEW: Return the current draft pool as JSON (used by rankings.js at page load)
    @GetMapping("/getRankings")
    public List<Player> getRankingsJson() {
        return rankingService.getDraftPool();
    }

    // Existing: return a roster for a team (used when team changes in the dropdown)
    @PostMapping("/getRoster")
    public List<Player> getRoster(@RequestParam String teamName) {
        return rankingService.getRoster(teamName);
    }

    // Existing: remove selected players (the "Remove Selected" button)
    @PostMapping("/removePlayers")
    public List<Player> removePlayers(@RequestParam List<String> playerNames) {
        List<Player> draftPool = rankingService.getDraftPool();
        draftPool.removeIf(p -> playerNames.contains(p.getPlayerName()));
        return draftPool;
    }
}