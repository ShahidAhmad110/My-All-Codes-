package calculator.oops;

import java.util.ArrayList;

public class Team {

    private String teamName;
    private ArrayList<Player> playerArrayList;

    public String getTeamName() {
        return teamName.substring(0, 3).toUpperCase();
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public ArrayList<Player> getPlayerArrayList() {
        return playerArrayList;
    }

    public void setPlayerArrayList(ArrayList<Player> playerArrayList) {
        this.playerArrayList = playerArrayList;
    }


}
