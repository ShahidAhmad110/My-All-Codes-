package calculator.oops;

import java.util.ArrayList;

public class MyPlayers {
    private String playName;
    private boolean isBatsman;
    private boolean isBolwer;

    private ArrayList<MyPlayers>myPlayersArrayList = new ArrayList<>();

    public MyPlayers(String playName, boolean isBatsman, boolean isBolwer) {
        this.playName = playName;
        this.isBatsman = isBatsman;
        this.isBolwer = isBolwer;
    }

    public ArrayList<MyPlayers> getMyPlayersArrayList() {
        return myPlayersArrayList;
    }

    public void setMyPlayersArrayList(ArrayList<MyPlayers> myPlayersArrayList) {
        this.myPlayersArrayList = myPlayersArrayList;
    }

    public String getPlayName() {
        return playName;
    }

    public void setPlayName(String playName) {
        this.playName = playName;
    }
}
