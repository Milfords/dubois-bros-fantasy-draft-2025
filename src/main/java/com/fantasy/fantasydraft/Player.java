package com.fantasy.fantasydraft;

public class Player {
	
	private int overallRank;
	private String playerName;
	private String positionRank;
	
	public Player(int overallRank, String playerName, String positionRank) {
		this.overallRank = overallRank;
		this.playerName = playerName;
		this.positionRank = positionRank;
	}
	
	public int getOverallRank() {
        return overallRank;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getPositionRank() {
        return positionRank;
    }

    @Override
    public String toString() {
        return "#" + overallRank + " " + playerName + " (" + positionRank + ")";
    }

}
