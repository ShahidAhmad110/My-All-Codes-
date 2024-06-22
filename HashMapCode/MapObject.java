package HashMapCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class MapObject {
    public static void main(String[] args) {
        Random random = new Random();
        int count = 0;
        int correctAnswer = 0;
        int wrongAnswer = 0;

        String right [] = new String[]{"Afghanistan is a Beautiful Country ", "Afghanistan popular fruits are (Apple, Mango, Pomegranates) "
                , " Popular places in Afghanistan (Balkh , Bamiyan , Kabul)   ", " Afghanistan Popular Games (Cricket , Buzkashi, Foodball, Wrestling) "
                , " Afghanistan popular Dry fruits are( Almonds ,Figs ,Dates )  ", " Afghanistan popular Vegetabales are (Peas , Onions ,Tomatoes)"};

        int numberOfQusetion = random.nextInt(5) + 1;
        HashMap<Character,Integer> countVawelHashMap = new HashMap<>();

        for (int i = 0; i < right[numberOfQusetion].length(); i++){
            char addVawel = right[numberOfQusetion].toLowerCase().charAt(i);

            if (addVawel == 'a' || addVawel == 'e' || addVawel == 'i' || addVawel == 'o' || addVawel == 'u'){
                count++;

                countVawelHashMap.put(addVawel,countVawelHashMap.getOrDefault(addVawel,0) + 1);

            }
        }
        System.out.println(right[numberOfQusetion]);

//

        System.out.println("Count A Value ");
        int acountValue = new Scanner(System.in).nextInt();

        System.out.println("Count E Value ");
        int ecountValue = new Scanner(System.in).nextInt();

        System.out.println("Count I Value ");
        int icountValue = new Scanner(System.in).nextInt();

        System.out.println("Count O Value ");
        int ocountValue = new Scanner(System.in).nextInt();

        System.out.println("Count U Value ");
        int ucountValue = new Scanner(System.in).nextInt();

        System.out.println("Map: " + countVawelHashMap);



        if (acountValue == countVawelHashMap.getOrDefault('a',0)){
            System.out.println("You Type Right Value For A ");
            ++correctAnswer;
        }else {
            System.out.println("You Type Wrong Value For A ");
            System.out.println("Total A are " + countVawelHashMap.get('a'));
            ++wrongAnswer;
        }
        if (ecountValue == countVawelHashMap.getOrDefault('e',0)){
            System.out.println("You Type Right Value For E ");
            ++correctAnswer;
        }else {
            System.out.println("You Type Wrong Value For E ");
            System.out.println("Total E are " + countVawelHashMap.get('e'));
            ++wrongAnswer;
        }


        if (icountValue == countVawelHashMap.getOrDefault('i',0)){
            System.out.println("You Type Right Value For I ");
            ++correctAnswer;
        }else {
            System.out.println("You Type Wrong Value For I ");
            System.out.println("Total I are " + countVawelHashMap.get('i'));
            ++wrongAnswer;
        }


        if (ocountValue == countVawelHashMap.getOrDefault('o',0)){
            System.out.println("You Type Right Value For O ");
            ++correctAnswer;
        }else {
            System.out.println("You Type Wrong Value For O ");
            System.out.println("Total O are " + countVawelHashMap.get('o'));
            ++wrongAnswer;
        }


        if (ucountValue == countVawelHashMap.getOrDefault('u',0)){
            System.out.println("You Type Right Value For U ");
            ++correctAnswer;
        }else {
            System.out.println("You Type Wrong Value For U ");
            System.out.println("Total U are " + countVawelHashMap.get('u'));
            ++wrongAnswer;
        }

        System.out.println("Total Correct Answer " + correctAnswer);
        System.out.println("Total Wrong Answer " + wrongAnswer);






    }
}



