package calculator.oops;

public class MyTeam {
    private int totalRuns ;
    private int totalBall;
    private int totalWicket;
    private int totalOver;
    private String myTeemName;
    private String MyTeamArrayList;


    public MyTeam() {
        this.totalRuns = totalRuns;
        this.totalBall = totalBall;
        this.totalWicket = totalWicket;
        this.totalOver = totalOver;


    }

    public void setTotalRuns(int totalRuns) {
        this.totalRuns = totalRuns;
    }


    public void setMyTeamArrayList(String myTeamArrayList) {
        MyTeamArrayList = myTeamArrayList;
    }

    public void setTotalWicket(int totalWicket) {
        this.totalWicket = totalWicket;
    }

    public void setMyTeemName(String myTeemName) {
        this.myTeemName = myTeemName;
    }

    public int getTotalRuns() {
        return totalRuns;
    }

    public int getTotalWicket() {
        return totalWicket;
    }

    public String getMyTeamName() {
        return myTeemName.substring(0,3).toUpperCase();
    }

    public String getMyTeamArrayList() {
        return MyTeamArrayList;
    }


}
