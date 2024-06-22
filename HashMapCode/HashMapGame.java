package HashMapCode;

import java.sql.Array;
import java.util.*;

public class HashMapGame {
    public static void main(String[] args) throws InterruptedException {

        Random random = new Random();
        boolean isAganin = true;



        do {
//            int count = 0;
//            int numberOfQuestion = random.nextInt(4) + 1;
//
//            HashMap<Character, Integer> countVawelHashMap = new HashMap<>();
//            String right[] = new String[]{"shahiada ", "ahmada ", "khana ", "gaula ", "alai "};
//
//            System.out.println("Count Each Vowels In " + right[numberOfQuestion]);
//
//                for (int i = 0; i < right[numberOfQuestion].length(); i++) {
//                    char addVawel = right[numberOfQuestion].charAt(i);
//                    System.out.println("Condition on: " + addVawel);
//
//                    if (addVawel == 'a' || addVawel == 'e' || addVawel == 'i' || addVawel == 'o' || addVawel == 'u') {
//                        count++;
//
//                        countVawelHashMap.put(addVawel,countVawelHashMap.getOrDefault(addVawel,0) + 1);
//                    }
//
//
//
//                }
//
//            System.out.println("A Count Answer?");
//            int aCountAnswer = new Scanner(System.in).nextInt();
//
//            System.out.println("E Count Answer?");
//            int eCountAnswer = new Scanner(System.in).nextInt();
//
//            System.out.println("I Count Answer?");
//            int iCountAnswer = new Scanner(System.in).nextInt();
//
//            System.out.println("O Count Answer?");
//            int oCountAnswer = new Scanner(System.in).nextInt();
//
//            System.out.println("U Count Answer?");
//            int uCountAnswer = new Scanner(System.in).nextInt();
//
//            System.out.println("Map: " + countVawelHashMap);
//            System.out.println("A: " + countVawelHashMap.get('a'));
//
//            if (aCountAnswer == countVawelHashMap.getOrDefault(" A ", 0)) {
//                System.out.println("Right Answer for A.");
//            } else {
//                System.out.println("You Enter Wrong Value ");
//                System.out.println("Total A Vowel Are " + countVawelHashMap.get('a'));
//            }


            int numberOfQuestion = random.nextInt(5)+ 1;
            int count = 0;
            int wrongAnswer = 0;
            int correctAnswer = 0;


            HashMap<Character , Integer > countVawelHashMap = new HashMap<>();
            String right[] = new String[]{"Afghanistan is a Beautiful Country ", "Afghanistan popular fruits are (Apple, Mango, Pomegranates) "
                    , " Popular places in Afghanistan (Balkh , Bamiyan , Kabul)   ", " Afghanistan Popular Games (Cricket , Buzkashi, Foodball, Wrestling) "
                    , " Afghanistan popular Dry fruits are( Almonds ,Figs ,Dates )  ", " Afghanistan popular Vegetabales are (Peas , Onions ,Tomatoes)"};
            for (int i = 0; i < right[numberOfQuestion].length(); i++){
                char addVawel = right[numberOfQuestion].toLowerCase().charAt(i);

                if (addVawel == 'a' || addVawel == 'e' || addVawel == 'i' || addVawel == 'o' || addVawel == 'u'){
                    count ++;
                    countVawelHashMap.put(addVawel,countVawelHashMap.getOrDefault(addVawel,0)+1);
                }

            }
            System.out.println(right[numberOfQuestion]);
            System.out.println("Count A Value ");
            int aCountAnswer = new Scanner(System.in).nextInt();

            System.out.println("Count E Value ");
            int eCountAnswer = new Scanner(System.in).nextInt();

            System.out.println("Count I Value ");
            int iCountAnswer = new Scanner(System.in).nextInt();

            System.out.println("Count O Value ");
            int oCountAnswer = new Scanner(System.in).nextInt();

            System.out.println("Count U Value ");
            int uCountAnswer = new Scanner(System.in).nextInt();

            System.out.println("Map " + countVawelHashMap);
            System.out.println("A " + countVawelHashMap.get('a'));


            if (aCountAnswer == countVawelHashMap.getOrDefault('a',0)){
                System.out.println("You Type Right Value ");
                ++correctAnswer;
            }else {
                System.out.println("You Type Wrong Value ");
                System.out.println("Total A are " + countVawelHashMap.get('a'));
                ++wrongAnswer;

            }

            if (eCountAnswer == countVawelHashMap.getOrDefault('e',0)){
                System.out.println("You Type Right Value ");
                ++correctAnswer;
            }else {
                System.out.println("You Type Wrong Value ");
                System.out.println("Total E are " + countVawelHashMap.get('e'));
                ++wrongAnswer;

            }

            if (aCountAnswer == countVawelHashMap.getOrDefault('i',0)){
                System.out.println("You Type Right Value ");
                ++correctAnswer;
            }else {
                System.out.println("You Type Wrong Value ");
                System.out.println("Total I are " + countVawelHashMap.get('i'));
                ++wrongAnswer;

            }

            if (aCountAnswer == countVawelHashMap.getOrDefault('o',0)){
                System.out.println("You Type Right Value ");
                ++correctAnswer;
            }else {
                System.out.println("You Type Wrong Value ");
                System.out.println("Total O are " + countVawelHashMap.get('a'));
                ++wrongAnswer;

            }

            if (aCountAnswer == countVawelHashMap.getOrDefault('u',0)){
                System.out.println("You Type Right Value ");
                ++correctAnswer;
            }else {
                System.out.println("You Type Wrong Value ");
                System.out.println("Total U are " + countVawelHashMap.get('u'));
                ++wrongAnswer;

            }
            System.out.println("Total Correct Answer " + correctAnswer);
            System.out.println("Total Wrong Answer " + wrongAnswer);


            System.out.println("Do You Wnat To Again (Yes / No) ?");
                String yesOrNo = new Scanner(System.in).next();
                if (yesOrNo.equals("yes")) {
                    isAganin = true;
                } else {
                    isAganin = false;
                }
        }while (isAganin) ;
    }
}



