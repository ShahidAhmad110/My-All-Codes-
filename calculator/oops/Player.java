package calculator.oops;

import java.util.ArrayList;

public class Player {

    private String playerName;
    private boolean isBowler;
    private boolean isBatsman;
    private ArrayList<MyPlayers>myPlayersArrayList = new ArrayList<>();

    public void Player(){

    }

    public Player(String playerName, boolean isBowler, boolean isBatsman) {
        this.playerName = playerName;
        this.isBowler = isBowler;
        this.isBatsman = isBatsman;

    }

    public void setMyPlayersArrayList(ArrayList<MyPlayers> myPlayersArrayList) {
        this.myPlayersArrayList = myPlayersArrayList;
    }

    public void setPlayerName(String playerName){
        this.playerName = playerName;
    }

    public String getPlayerName(){
        return this.playerName;
    }

    public boolean isBowler() {
        return isBowler;
    }

    public void setBowler(boolean bowler) {
        isBowler = bowler;
    }

    public boolean isBatsman() {
        return isBatsman;
    }

    public ArrayList<MyPlayers> getMyPlayersArrayList() {
        return myPlayersArrayList;
    }

    public void setBatsman(boolean batsman) {
        isBatsman = batsman;
    }


}
