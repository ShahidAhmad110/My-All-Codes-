package calculator.oops;

import java.util.ArrayList;

public class TeamPlaying {

    private int totalruns;
    private int totalWicket;
    private ArrayList<Integer> allRunsArrayList;
    public void setTotalruns(int totalruns) {
        this.totalruns = totalruns;
    }

    public void setTotalWicket(int totalWicket) {
        this.totalWicket = totalWicket;
    }


    public int getTotalruns() {
        return totalruns;
    }


    public int getTotalWicket() {
        return totalWicket;
    }

    public int target() {
        return this.totalruns + totalWicket;
    }


    public ArrayList<Integer> getAllRunsArrayList() {
        return allRunsArrayList;
    }

    public void setAllRunsArrayList(ArrayList<Integer> allRunsArrayList) {
        this.allRunsArrayList = allRunsArrayList;
    }

    @Override
    public String toString() {
        return "TeamPlaying{" +
                "totalruns=" + totalruns +
                ", totalWicket=" + totalWicket +
                ", allRunsArrayList=" + allRunsArrayList +
                '}';
    }
}