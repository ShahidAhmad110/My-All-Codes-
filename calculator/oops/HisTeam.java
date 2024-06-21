package calculator.oops;

import java.util.ArrayList;

public class HisTeam {
    private int totalRuns;
    private int totalWicket;
    private String hisPlsyerName;
    private String teams;
    private ArrayList<Integer> allRunsArrayList;
    private ArrayList<HisPlaying>hisPlayingsArrayList = new ArrayList<>();



    public void setTotalRuns(int totalRuns) {
        this.totalRuns = totalRuns;
    }

    public void setTotalWicket(int totalWicket) {
        this.totalWicket = totalWicket;
    }

    public void setHisPlsyerName(String hisPlsyerName) {
        this.hisPlsyerName = hisPlsyerName;
    }


    public ArrayList<HisPlaying> getHisPlayingsArrayList() {
        return hisPlayingsArrayList;
    }

    public void setHisTeamPlayingsArrayList(ArrayList<HisPlaying> hisTeamPlayingsArrayList) {
        this.hisPlayingsArrayList = hisTeamPlayingsArrayList;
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



    public ArrayList<Integer> getAllRunsArrayList() {
        return allRunsArrayList;
    }

    public int getTotalWicket() {
        return totalWicket;
    }

    public String getHisPlsyerName() {
        return hisPlsyerName;
    }

    public String getTeams() {
        return teams;
    }
}
