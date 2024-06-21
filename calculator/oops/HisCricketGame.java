package calculator.oops;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class HisCricketGame {
    public static void main(String[] args) {

        Random random = new Random();
        boolean isStratNextInning = true;

        ArrayList<HisTeam> hisTeamsArrayList = new ArrayList<>();
        int numberOfPlayed = 0;


        String teams [] = new String[] { "  Pakistan" , "  Afghanistan" , "  India" , "  New Zealand"};

        for (int i = 0; i < teams.length; i++){
            System.out.println((i + 1 ) + "." + teams[i]);
        }
            System.out.println("Choose A Team");
            int teamA = new Scanner(System.in).nextInt();



            HisTeam teamOneObject = new HisTeam();
            teamOneObject.setHisPlsyerName(teams[teamA -1]);

            ArrayList<HisPlaying>teamOneObjectArrayList = new ArrayList<>();
            teamOneObjectArrayList.add(new HisPlaying("sha",false,true));
            teamOneObjectArrayList.add(new HisPlaying("jan",true,false));
            teamOneObjectArrayList.add(new HisPlaying("shah",true,true));
            teamOneObject.setHisTeamPlayingsArrayList(teamOneObjectArrayList);
            for (HisPlaying sd: teamOneObject.getHisPlayingsArrayList()){
                System.out.println(sd.getPlayerName());
            }

            System.out.println("Choose B Team");
            int teamB = new Scanner(System.in).nextInt();
            HisTeam teamTwoObject = new HisTeam();
            teamTwoObject.setHisPlsyerName(teams[teamB -1]);

            ArrayList<HisPlaying>teamTwoObjectArrayList = new ArrayList<>();
            teamTwoObjectArrayList.add(new HisPlaying("wer",false,true));
            teamTwoObjectArrayList.add(new HisPlaying("asd",true,false));
            teamTwoObjectArrayList.add(new HisPlaying("dsa",true,true));
            teamTwoObject.setHisTeamPlayingsArrayList(teamTwoObjectArrayList);
            for (HisPlaying sd: teamTwoObject.getHisPlayingsArrayList()){
            System.out.println(sd.getPlayerName());
        }

        int toss = random.nextInt(2) + 1;
            if (toss == 1){
                System.out.println(teams[teamA -1] + " Won The Toss ");
            }else {
                System.out.println(teams[teamB -1] + " Won The Toss ");
            }


            do {

            numberOfPlayed++;
            int totalRuns = 0;
            int totalWicket = 1;
            int totalOver = 5 * 6;

            ArrayList<Integer> allRunsArrayList = new ArrayList<>();

            for (int i = 0; i < totalOver; i++) {

                int randomRuns = random.nextInt(6);

                if (randomRuns == 5) {
                    System.out.println("Out");
                    System.out.println("You Loss A Wicket");
                    ++totalWicket;
                } else if (randomRuns == 6) {
                    allRunsArrayList.add(6);
                    totalRuns += 6;
                } else if (randomRuns == 4) {
                    allRunsArrayList.add(4);
                    totalRuns += 4;
                } else if (randomRuns == 3) {
                    allRunsArrayList.add(3);
                    totalRuns += 3;
                } else if (randomRuns == 2) {
                    allRunsArrayList.add(2);
                    totalRuns += 2;
                } else if (randomRuns == 1) {
                    allRunsArrayList.add(1);
                    totalRuns += 1;
                } else if (randomRuns == 0) {
                    System.out.println("Miss Ball");
                    totalRuns += 0;
                }
                System.out.println(" Runs: " + randomRuns);

            }
            HisTeam hisTeam = new HisTeam();
            hisTeam.setTotalRuns(totalRuns);
            hisTeam.setTotalWicket(totalWicket);
            hisTeam.setAllRunsArrayList(allRunsArrayList);

            hisTeamsArrayList.add(hisTeam);

            if (numberOfPlayed < 2) {
                System.out.println("Start Next Inning (Yes/No)");
                String nextInning = new Scanner(System.in).next().toLowerCase();
                if (nextInning.equals("yes")) {
                    isStratNextInning = true;
                } else {
                    isStratNextInning = false;
                }
            } else {
                isStratNextInning = false;
            }

        } while (isStratNextInning);


        System.out.println("Total Teams Played " + hisTeamsArrayList.size());
        HisTeam teamOne = hisTeamsArrayList.get(0);
        HisTeam teamTwo = hisTeamsArrayList.get(1);

        System.out.println("*********** Match Details ***************");
        System.out.println("***************" + teamOneObject.getHisPlsyerName() + " ******************");
        System.out.println(teamOneObject.getHisPlsyerName() + " Runs: " + teamOne.getTotalRuns());
        System.out.println(teamOneObject.getHisPlsyerName() + " Wicket " + teamOne.getTotalWicket());

        System.out.println("********** " + teamTwoObject.getHisPlsyerName() + " **********");
        System.out.println(teamTwoObject.getHisPlsyerName() + " Runs: " + teamTwo.getTotalRuns());
        System.out.println(teamTwoObject.getHisPlsyerName() + " Wicket " + teamTwo.getTotalWicket());

        if (teamOne.getTotalRuns() > teamTwo.getTotalRuns()) {
            System.out.println(teamOneObject.getHisPlsyerName() + " Won Whit Difference");
            System.out.println("Runs: " + (teamOne.getTotalRuns() - teamTwo.getTotalRuns()));
            System.out.println("Wicket: " + (10 - teamOne.getTotalWicket()));
        }
        else if (teamTwo.getTotalRuns() > teamOne.getTotalRuns()) {
                System.out.println(teamTwoObject.getHisPlsyerName() + " Won Whit Difference ");
                System.out.println("Runs: " + Math.abs(teamOne.getTotalRuns() - teamTwo.getTotalRuns()));
                System.out.println("Wicket: " + (10 - teamTwo.getTotalWicket()));
            } else {
                System.out.println("Match Drepped ");
            }
        }
}
