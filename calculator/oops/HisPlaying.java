package calculator.oops;

public class HisPlaying {
    private String PlayerName;
    private boolean isBolwer;
    private boolean isBatsman;

    public HisPlaying(String teamName) {
        this.PlayerName = teamName;
    }

    public HisPlaying(String playerName, boolean isBolwer, boolean isBatsman) {
        PlayerName = playerName;
        this.isBolwer = isBolwer;
        this.isBatsman = isBatsman;
    }

    public void setBolwer(){
        this.isBolwer = isBolwer;
    }
    public void setBatsman(){
        this.isBatsman = isBatsman;
    }
    public boolean getBatsman(){
        return isBatsman;
    }
    public boolean getBolwer(){
        return isBolwer;
    }
    public void setPlayerName(String playerName) {
        this.PlayerName = playerName;
    }

    public String getPlayerName() {
        return PlayerName;
    }
}
