package calculator.oops;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class newCricketGames {
    public static void main(String[] args) {

        Random random = new Random();


        String team [] = new  String []{"Pak ", "Afg ", "Ind ", "New "};
        for (int i = 0; i < team.length; i++){
            System.out.println((1 + i + " " + team[i]));
        }
        System.out.println("Choose Team A");
        int teamA = new Scanner(System.in).nextInt();

       newTeam teamOneObject = new newTeam();
       teamOneObject.setTeamName(team[teamA - 1]);

        System.out.println("Choose Team B");
        int teamB = new Scanner(System.in).nextInt();

        newTeam teamTwoObject = new newTeam();
        teamOneObject.setTeamName(team[teamB - 1]);

        int toss = random.nextInt(2) + 1;
        if (toss == 1 ){
            System.out.println(team[teamA]  + " Won The Toss");
        }else {
            System.out.println(team[teamB]  + " Won The Toss");
        }

        int totalRans = 0;
        int totalWictek = 0;
        int totalOver = 6 * 5;

        ArrayList<Integer> allRunsArrayList = new ArrayList<>();

        for (int i = 0 ; i < totalOver; i++) {

            int randomRuns = random.nextInt(7);

            if (randomRuns == 5) {
                System.out.println("You Loss A Wicket ");
                ++totalWictek;
            } else if (randomRuns == 6) {
                allRunsArrayList.add(6);
                totalRans += 6;
            } else if (randomRuns == 4) {
                allRunsArrayList.add(4);
                totalRans += 4;
            } else if (randomRuns == 3) {
                allRunsArrayList.add(3);
                totalRans += 3;
            } else if (randomRuns == 2) {
                allRunsArrayList.add(2);
                totalRans += 2;
            } else if (randomRuns == 1) {
                allRunsArrayList.add(1);
                totalRans += 1;
            }else if (randomRuns == 0){
                System.out.println("You Miss A Ball");
                allRunsArrayList.add(0);
                totalRans += 0;
            }
            System.out.println("Runs " + randomRuns);
        }


    }
}
