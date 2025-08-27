package com.fantasy.fantasydraft;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;

@RestController
public class RankingController {

    private final RankingService rankingService;

    //Constructor injection
    public RankingController(RankingService rankingService) {
        this.rankingService = rankingService;
    }

    //Return the current draft pool as JSON (used by rankings.js at page load)
    @GetMapping("/getRankings")
    public List<Player> getRankingsJson(HttpSession session) {
        List<Player> draftPool = (List<Player>) session.getAttribute("userRankings");
        
        if (draftPool == null) {
        	draftPool = new ArrayList<>(rankingService.getDraftPool());
        	session.setAttribute("userRankings", draftPool);
        }
        
        return draftPool;
    }

    //Existing: return a roster for a team (used when team changes in the dropdown)
    @PostMapping("/getRoster")
    public List<Player> getRoster(@RequestParam String teamName) {
        return rankingService.getRoster(teamName);
    }

    //Existing: remove selected players (the "Remove Selected" button)
    @PostMapping("/removePlayers")
    public List<Player> removePlayers(@RequestParam List<String> playerNames, HttpSession session) {
        List<Player> draftPool = (List<Player>) session.getAttribute("userRankings");
        
        if (draftPool == null) {
        	//Initialize session if missing
        	draftPool = new ArrayList<>(rankingService.getDraftPool());
        	session.setAttribute("userRankings", draftPool);
        }
        
        draftPool.removeIf(p -> playerNames.contains(p.getPlayerName()));
        return draftPool;
    }
    
    @PostMapping("/resetDraftPool")
    public List<Player> resetDraftPool(HttpSession session) {
        // Reset only the user's session draft pool to a fresh copy
        List<Player> freshDraftPool = new ArrayList<>(rankingService.getDraftPool());
        session.setAttribute("userRankings", freshDraftPool);
        return freshDraftPool;
    }
    
}