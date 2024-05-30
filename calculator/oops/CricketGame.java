package calculator.oops;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class CricketGame {
    public static void main(String[] args) {

        Random random = new Random();
        boolean isToStartNextInning = true;

        String teams[] = new String[]{"Pakistan ", "Afghanistan", "India", "New Zealand"};
        for (int i = 0; i < teams.length; i++) {
            System.out.println((i + 1) + ". " + teams[i]);

        }
        ArrayList<TeamPlaying> teamPlayingArrayList = new ArrayList<>();
        int numberOfTeamsPlayed = 0;


        System.out.println("Choose A Team ");
        int teamA = new Scanner(System.in).nextInt();



        Team teamOneObject = new Team();
        teamOneObject.setTeamName(teams[teamA - 1]);

        ArrayList<Player> teamOnePlayerArrayList = new ArrayList<>();
        teamOnePlayerArrayList.add(new Player("Ab", false, true));
        teamOnePlayerArrayList.add(new Player("Ac", false, true));
        teamOnePlayerArrayList.add(new Player("Ad", false, true));
        teamOnePlayerArrayList.add(new Player("Ae", false, true));
        teamOnePlayerArrayList.add(new Player("Af", true, true));
        teamOnePlayerArrayList.add(new Player("Ag", true, true));
        teamOneObject.setPlayerArrayList(teamOnePlayerArrayList);
        for (Player tp: teamOneObject.getPlayerArrayList()){
            System.out.println(tp);
        }


        System.out.println("Choose B Team ");
        int teamB = new Scanner(System.in).nextInt();
        Team teamTwoObject = new Team();
        teamTwoObject.setTeamName(teams[teamB - 1]);

        ArrayList<Player> teamTwoPlayerArrayList = new ArrayList<>();
        teamTwoPlayerArrayList.add(new Player("Zb", false, true));
        teamTwoPlayerArrayList.add(new Player("Zc", false, true));
        teamTwoPlayerArrayList.add(new Player("Zd", false, true));
        teamTwoPlayerArrayList.add(new Player("Ze", false, true));
        teamTwoPlayerArrayList.add(new Player("Zf", true, true));
        teamTwoPlayerArrayList.add(new Player("Zg", true, true));
        teamTwoObject.setPlayerArrayList(teamTwoPlayerArrayList);
        for (Player tp: teamTwoObject.getPlayerArrayList()){
            System.out.println(tp);
        }

        int toss = random.nextInt(2) + 1;
        if (toss == 1) {
            System.out.println(teams[teamA - 1] + " Won The Toss");
        } else {
            System.out.println(teams[teamB - 1] + " Won The Toss");
        }
        do {

            numberOfTeamsPlayed++;
            int totalruns = 0;
            int totalOvers = 5 * 6;
            int totalWicket = 1;

            ArrayList<Integer> allRunsArrayList = new ArrayList<>();

            for (int i = 0; i < totalOvers; i++) {

                int randomRuns = random.nextInt(7);


                if (randomRuns == 5) {
                    System.out.println("Out");
                    System.out.println("You loss A Wicket");
                    ++totalWicket;

                } else if (randomRuns == 6) {
                    allRunsArrayList.add(6);
                    totalruns += 6;

                } else if (randomRuns == 4) {
                    allRunsArrayList.add(4);
                    totalruns += 4;

                } else if (randomRuns == 2) {
                    allRunsArrayList.add(2);
                    totalruns += 2;

                } else if (randomRuns == 1) {
                    allRunsArrayList.add(1);
                    totalruns += 1;

                } else if (randomRuns == 0) {
                    System.out.println("Missed Ball");
                    totalruns += 0;
                }
                System.out.println("Runs: " + randomRuns);
            }  // for loop ends

            if (totalWicket >= 10) {
                System.out.println("All Out");
                System.exit(0);
            }

            TeamPlaying teamPlaying = new TeamPlaying();
            teamPlaying.setTotalruns(totalruns);
            teamPlaying.setTotalWicket(totalWicket);
            teamPlaying.setAllRunsArrayList(allRunsArrayList);

            teamPlayingArrayList.add(teamPlaying);

            System.out.println("******************** Printing Target **********************");
            System.out.println("Target Runs: " + teamPlaying.getTotalruns());

            System.out.println("*********************** Printing Wickets *********************8");
            System.out.println("All Wicket " + teamPlaying.getTotalWicket());

            if (numberOfTeamsPlayed < 2) {
                System.out.println("Start Next Inning (Yes/No)?");
                String bat = new Scanner(System.in).next().toLowerCase();
                if (bat.equals("yes")) {
                    isToStartNextInning = true;
                } else {
                    isToStartNextInning = false;
                }
            } else {
                isToStartNextInning = false;
            }

        } while (isToStartNextInning);

            System.out.println("Total Teams Played: " + teamPlayingArrayList.size());
            TeamPlaying teamPlayingOne = teamPlayingArrayList.get(0);
            TeamPlaying teamPlayingTwo = teamPlayingArrayList.get(1);

            System.out.println("********************* Teams Statistics ********************");
            System.out.println("****************************** " + teamOneObject.getTeamName() + " ******************************* ");
            System.out.println(" Runs: "  +  teamPlayingOne.getTotalruns());
            System.out.println(" Wickets: " +  teamPlayingOne.getTotalWicket());

            System.out.println("************************  " + teamTwoObject.getTeamName() + " ***************************** ");
            System.out.println("Runs: " + teamPlayingTwo.getTotalruns());
            System.out.println("Wickets: "+ teamPlayingTwo.getTotalWicket());

            if (teamPlayingOne.getTotalruns() > teamPlayingTwo.getTotalruns()) {
                System.out.println(teamOneObject.getTeamName() +  " Won The Match With Difference: ");
                System.out.println("Runs : " + (teamPlayingTwo.getTotalruns() - teamPlayingOne.getTotalruns()));
                System.out.println("Wickets : " + (10 - teamPlayingOne.getTotalWicket()));
            } else if (teamPlayingTwo.getTotalruns() > teamPlayingOne.getTotalruns()) {
                System.out.println(teamTwoObject.getTeamName() + " Won The Match With Difference ");
                // int result = 5;
                // int sum = result > 5 ? 10 : 0;
                /**
                 * if(result >5){
                 * sum = 10;
                 * }else{
                 * sum =0
                 * }
                 *
                 * out condition
                 * if(result < 0){
                 * sout( -1 * result)
                 * }else{
                 * sout(result)
                 * }
                 */
                System.out.println("Runs : " + Math.abs(teamPlayingOne.getTotalruns() - teamPlayingTwo.getTotalruns()));
                System.out.println("Wickets : " + (10 - teamPlayingTwo.getTotalWicket()));
            } else {
                System.out.println("Matched Dropped.");
            }
        }
}