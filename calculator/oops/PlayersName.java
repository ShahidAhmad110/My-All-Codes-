package calculator.oops;

public class PlayersName {

    private String pakTeamPlayers;
    private String fullplayers;
    private String batsman;
    private String bolwer;
    private String allrounder;
    private String afgTeamPlayers;
    private String indTeamPlayers;
    private String newTeamPlayers;

    public PlayersName(String batsman, String bolwer, String allrounder) {
        this.batsman = batsman;
        this.bolwer = bolwer;
        this.allrounder = allrounder;
    }

    public String getPakTeamPlayers() {
        return pakTeamPlayers;
    }

    public void setPakTeamPlayers(String pakTeamPlayers) {
        this.pakTeamPlayers = pakTeamPlayers;
    }

    public String getBatsman() {
        return batsman;
    }

    public void setBatsman(String batsman) {
        this.batsman = batsman;
    }

    public String getBolwer() {
        return bolwer;
    }

    public void setBolwer(String bolwer) {
        this.bolwer = bolwer;
    }

    public String getAllrounder() {
        return allrounder;
    }

    public void setAllrounder(String allrounder) {
        this.allrounder = allrounder;
    }

    public String getAfgTeamPlayers() {
        return afgTeamPlayers;
    }

    public void setAfgTeamPlayers(String afgTeamPlayers) {
        this.afgTeamPlayers = afgTeamPlayers;
    }

    public String getIndTeamPlayers() {
        return indTeamPlayers;
    }

    public void setIndTeamPlayers(String indTeamPlayers) {
        this.indTeamPlayers = indTeamPlayers;
    }

    public String getNewTeamPlayers() {
        return newTeamPlayers;
    }

    public void setNewTeamPlayers(String newTeamPlayers) {
        this.newTeamPlayers = newTeamPlayers;
    }

    public PlayersName(String fullplayers) {
        this.fullplayers = fullplayers;
    }
}
