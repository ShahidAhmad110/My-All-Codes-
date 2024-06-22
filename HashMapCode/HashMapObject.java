package HashMapCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class HashMapObject {

    public static void main(String[] args) {

        Random random = new Random();
        int correctAnswer = 0;
        int wrongAnswer = 0;



        int numberOfQuestion = random.nextInt(5) + 1;
        HashMap<Character, Integer> countVawelHashMap = new HashMap<>();
//        HashMap<Character ,MapObject> correctAnswerHashMap = new HashMap<>();
//        ArrayList<MapObject> wrongAnswerArrayList = new ArrayList<>();


        String right[] = new String[]{"Afghanistan is a Beautiful Country ", "Afghanistan popular fruits are (Apple, Mango, Pomegranates) "
                , " Popular places in Afghanistan (Balkh , Bamiyan , Kabul)   ", " Afghanistan Popular Games (Cricket , Buzkashi, Foodball, Wrestling) "
                , " Afghanistan popular Dry fruits are( Almonds ,Figs ,Dates )  ", " Afghanistan popular Vegetabales are (Peas , Onions ,Tomatoes)"};


        int count = 0;
        for (int i = 0; i < right[numberOfQuestion].length(); i++) {
            char addVawel = right[numberOfQuestion].toLowerCase().charAt(i);

            if (addVawel == 'a' || addVawel == 'e' || addVawel == 'i' || addVawel == 'o' || addVawel == 'u'){
            count++;

            countVawelHashMap.put(addVawel, countVawelHashMap.getOrDefault(addVawel, 0) + 1);

        }
        }



        System.out.println(right[numberOfQuestion]);

            System.out.println("A Count Answer ");
            int acountAnswer = new Scanner(System.in).nextInt();

            System.out.println("E Count Answer ");
            int ecountAnswer = new Scanner(System.in).nextInt();

            System.out.println("I Count Answer ");
            int icountAnswer = new Scanner(System.in).nextInt();

            System.out.println("O Count Answer ");
            int ocountAnswer = new Scanner(System.in).nextInt();

            System.out.println("U Count Answer ");
            int ucountAnswer = new Scanner(System.in).nextInt();

        MapObject mapObject = new MapObject();

            System.out.println("Map " + countVawelHashMap);
            System.out.println("A " + countVawelHashMap.get('a'));

            if (acountAnswer == countVawelHashMap.getOrDefault('a', 0)) {
                System.out.println("Right Value For A ");
                ++correctAnswer;
            } else {
                System.out.println("You Type Wrong Value ");
                System.out.println("Total A are " + countVawelHashMap.get('a'));
                ++wrongAnswer;
            }

        System.out.println("E " + countVawelHashMap.get('e'));

        if (ecountAnswer == countVawelHashMap.getOrDefault('e', 0)) {
            System.out.println("Right Value For E ");
            ++correctAnswer;
        } else {
            System.out.println("You Type Wrong Value ");
            System.out.println("Total E are " + countVawelHashMap.get('e'));
            ++wrongAnswer;
        }
        System.out.println("I " + countVawelHashMap.get('i'));

        if (icountAnswer == countVawelHashMap.getOrDefault('i', 0)) {
            System.out.println("Right Value For I ");
            ++correctAnswer;
        } else {
            System.out.println("You Type Wrong Value ");
            System.out.println("Total I are " + countVawelHashMap.get('i'));
            ++wrongAnswer;
        }
        System.out.println("O " + countVawelHashMap.get('o'));

        if (ocountAnswer == countVawelHashMap.getOrDefault('o', 0)) {
            System.out.println("Right Value For O ");
            ++correctAnswer;
        } else {
            System.out.println("You Type Wrong Value ");
            System.out.println("Total O are " + countVawelHashMap.get('o'));
            ++wrongAnswer;
        }

        System.out.println("U " + countVawelHashMap.get('u'));

        if (ucountAnswer == countVawelHashMap.getOrDefault('o', 0)) {
            System.out.println("Right Value For U ");
            ++correctAnswer;
        } else {
            System.out.println("You Type Wrong Value ");
            System.out.println("Total U are " + countVawelHashMap.get('u'));
            ++wrongAnswer;
        }
        System.out.println("Total Wrong Answer " + wrongAnswer);
        System.out.println("Total Correct Answer " + correctAnswer);

    }

    }



