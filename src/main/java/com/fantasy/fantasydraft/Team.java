package com.fantasy.fantasydraft;

import java.util.List;

public class Team {
	
	private String teamName;
	private List<Player> keepers;
	
	public Team(String teamName, List<Player> keepers) {
		this.teamName = teamName;
		this.keepers = keepers;
	}
	
	public String getTeamName() { return teamName; }
	
	public List<Player> getKeepers() { return keepers; }

}
