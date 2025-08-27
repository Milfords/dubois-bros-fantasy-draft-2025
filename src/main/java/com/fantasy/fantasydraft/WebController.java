package com.fantasy.fantasydraft;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class WebController {

    private final RankingService rankingService;

    public WebController(RankingService rankingService) {
        this.rankingService = rankingService;
    }

    @GetMapping("/")
    public String showRankings(HttpSession session, Model model) {

        if (session.getAttribute("userRankings") == null) {
            session.setAttribute("userRankings", new ArrayList<>(rankingService.getDraftPool()));
        }

        // ✅ Make sure team names are available for the dropdown
        model.addAttribute("teamNames", rankingService.getTeamKeepers().keySet());

        // You can keep this if you still render any server-side rows, but the table is now JS-driven.
        model.addAttribute("rankings", session.getAttribute("userRankings"));

        return "rankings";
    }
}