package calculator.oops;

import java.util.ArrayList;

public class TeamPlayers {
    private int totalRuns;
    private String teamName;
    private String teamPlayersName;
    private int totalWicket;
    private String hisTeamName;
    private String teams;
    private ArrayList<Integer> allRunsArrayList;



    public void setTotalRuns(int totalRuns) {
        this.totalRuns = totalRuns;
    }

    public void setTeamPlayersName(String teamPlayersName) {
        this.teamPlayersName = teamPlayersName;
    }

    public void setTotalWicket(int totalWicket) {
        this.totalWicket = totalWicket;
    }

    public void setHisTeamName(String hisTeamName) {
        this.hisTeamName = hisTeamName;
    }

    public void setAllRunsArrayList(ArrayList<Integer> allRunsArrayList) {
        this.allRunsArrayList = allRunsArrayList;
    }


    public void setTeams(String teams) {
        this.teams = teams;
    }

    public int getTotalRuns() {
        return totalRuns;
    }

    public String getTeamPlayersName() {
        return teamPlayersName;
    }

    public ArrayList<Integer> getAllRunsArrayList() {
        return allRunsArrayList;
    }

    public int getTotalWicket() {
        return totalWicket;
    }

    public String getHisTeamName() {
        return hisTeamName;
    }

    public String getTeams() {
        return teams;
    }


    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getTeamName() {
        return teamName;
    }
}


