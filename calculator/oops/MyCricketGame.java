package calculator.oops;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class MyCricketGame {
    public static void main(String[] args) {

        Random random = new Random();
        boolean isToStartNextInning = true;
        ArrayList<MyTeam>MyTeamArrayList = new ArrayList<>();
        int numberTeamPlayed = 0;

        String teams [] = new String[]{"Pakistan" , "Afghanistan" , "India" , "NewZealand"};
        for (int i = 0; i < teams.length; i++){
            System.out.println((i + 1) + " " + teams[i]);
        }
        System.out.println("Chose A Team");
        int teamA = new Scanner(System.in).nextInt();

        MyTeam  teamOneObject = new MyTeam();
        teamOneObject.setMyTeemName(teams[teamA -1]);

        ArrayList<MyPlayers>teamOneObjectArrayList = new ArrayList<>();
        teamOneObjectArrayList.add(new MyPlayers("ew",false,true));
        teamOneObjectArrayList.add(new MyPlayers("gfg",false,true));
        for (MyPlayers jj: teamOneObjectArrayList){
            System.out.println(jj.getPlayName());
        }


        System.out.println("Chose B Team");
        int teamB = new Scanner(System.in).nextInt();

        MyTeam teamTwoObject = new MyTeam();
        teamTwoObject.setMyTeemName(teams[teamB -1]);
        ArrayList<MyPlayers>teamTwoObjectArrayList = new ArrayList<>();
        teamTwoObjectArrayList.add(new MyPlayers("rer",false,true));
        teamTwoObjectArrayList.add(new MyPlayers("asad",false,true));
        for (MyPlayers jj: teamTwoObjectArrayList){
            System.out.println(jj.getPlayName());
        }
        int toss = random.nextInt(2) + 1;

        if (toss == 1) {
            System.out.println(teams[teamA -1] + " Won The Toss");
        } else {
            System.out.println(teams[teamB -1] + " Won The Toss");
        }


        do {
            ++numberTeamPlayed;
            int totalRuns = 0;
            int totalWicket = 1;
            int totalOvers = 5 * 6;

            ArrayList<Integer>allRunsArrayList = new ArrayList<>();



            for (int i = 0; i < totalOvers; i++) {

                int runs = random.nextInt(7);

                if (runs == 5) {
                    System.out.println("Out");
                    System.out.println("You Loss A Wicket");
                    ++totalWicket;

                } else if (runs == 6) {
                    allRunsArrayList.add(6);
                    totalRuns += 6;

                } else if (runs == 4) {
                    allRunsArrayList.add(4);
                    totalRuns += 4;

                } else if (runs == 3) {
                    allRunsArrayList.add(3);
                    totalRuns += 3;

                } else if (runs == 2) {
                    allRunsArrayList.add(2);
                    totalRuns += 2;

                } else if (runs == 1) {
                    allRunsArrayList.add(1);
                    totalRuns += 1;

                } else if (runs == 0) {
                    System.out.println("Miss Ball");
                    totalRuns += 0;
                }
                System.out.println("Runs: " + runs);
            }

            MyTeam myTeam = new MyTeam();
            myTeam.setTotalRuns(totalRuns);
            myTeam.setTotalWicket(totalWicket);
            myTeam.setMyTeemName(myTeam.getMyTeamName());

            MyTeamArrayList.add(myTeam);


            System.out.println("************* Total Runs *********************");
            System.out.println("Target Runs " + myTeam.getTotalRuns());

            System.out.println("************* Total Wicket ********************");
            System.out.println("Total Wicket " + myTeam.getTotalWicket());

            if (numberTeamPlayed < 2){
            System.out.println("Start Next Inning (Yes / No ?)");
            String nextInning = new Scanner(System.in).next().toLowerCase();
            if (nextInning.equals("yes")) {
                isToStartNextInning = true;
            } else {
                isToStartNextInning = false;
            }
            }else {
                isToStartNextInning = false;
            }
        } while (isToStartNextInning);


        System.out.println("Total Team Palyed " + MyTeamArrayList.size());
        MyTeam teamOne = MyTeamArrayList.get(0);
        MyTeam teamTwo = MyTeamArrayList.get(1);


        System.out.println("*********** Team Details ************");
        System.out.println("************" + teamOneObject.getMyTeamName() + "**************");
        System.out.println(teamOneObject.getMyTeamName() + " Runs: " + teamOne.getTotalRuns());
        System.out.println(teamOneObject.getMyTeamName() + " Wicket " + teamOne.getTotalWicket());

        System.out.println("************" + teamTwoObject.getMyTeamName()+ "************");
        System.out.println(teamTwoObject.getMyTeamName() + " Runs " + teamTwo.getTotalRuns());
        System.out.println(teamTwoObject.getMyTeamName() + " Wicket " + teamTwo.getTotalWicket());

        if (teamOne.getTotalRuns() > teamTwo.getTotalRuns()){
            System.out.println(teamOneObject.getMyTeamName() + " Won The Match Whit Difference ");
            System.out.println("Runs " +Math.abs (teamTwo.getTotalRuns() - teamOne.getTotalRuns()));
            System.out.println("Wicket " + (10 - teamTwo.getTotalWicket()));
        }

        if (teamTwo.getTotalRuns() > teamOne.getTotalRuns()){
            System.out.println(teamTwoObject.getMyTeamName() + " Won The Match Whit Difference");
            System.out.println("Runs " + Math.abs (teamOne.getTotalRuns() - teamTwo.getTotalRuns()));
            System.out.println("Wicket " + (10 - teamTwo.getTotalWicket()));
        }else {
            System.out.println("Match Drepped");
        }

    }
}
