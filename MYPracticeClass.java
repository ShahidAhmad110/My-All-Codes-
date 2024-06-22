import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class MYPracticeClass {
    public static void main(String[] args) {

//////        EvenNumber
//        Scanner he = new Scanner(System.in);
//        int targetNumber = 0;
//        int  evenNumber = 0;
//
//        System.out.println("Enter Target Number ");
//        targetNumber = he.nextInt();
//
//        int evenNumberArray [] = new int[targetNumber];
//        for (int i = 0; i < targetNumber; i++){
//            if (i % 2 == 0){
//                evenNumberArray[evenNumber] = i;
//                evenNumber ++;
//            }
//        }
//
//        for (int i = 0; i < evenNumberArray.length; i++){
//            System.out.println("All Even Number " + evenNumberArray[i]);
//        }

//////      Difference Between Odd and Even Number
//        Scanner he = new Scanner(System.in);
//        int targetNumber = 0;
//
//        System.out.println("Enter Target Number ");
//        targetNumber = he.nextInt();
//
//        int arraySize = targetNumber / 2;
//        int evenNumber = arraySize -1;
//        int oddNumber = arraySize -1;
//
//
//
//        double evenNumberArray [] = new double[arraySize];
//        double oddNumberArray [] = new double[arraySize];
//
//        for (int i = 0; i < evenNumberArray.length; i++){
//            if (i % 2 == 0){
//                evenNumberArray[evenNumber] = i;
//                --evenNumber;
//            }else {
//                oddNumberArray[oddNumber] = i;
//                --oddNumber;
//            }
//        }
//        for (int i = 0; i < evenNumberArray.length; i++){
//            System.out.println("Even Number Item " + evenNumberArray[i]);
//        }
//        System.out.println("*****************************************");
//        for (int i = 0; i < oddNumberArray.length; i++){
//            System.out.println("Odd Number Item " + oddNumberArray[i]);
//        }

//////        Difference Between Given Odd and Even Number
//        int evenNumberCount = 0;
//
//        int she [] = new int[] {1,3,4,5,6,7,8,9,2,10};
//        System.out.println("Array " + she.length);
//
//        for (int i = 0; i < she.length; i++){
//            if (she[i] % 2 == 0){
//                ++evenNumberCount;
//            }
//        }
//        double evenNumberArray [] = new double[evenNumberCount];
//        double oddNumberArray [] = new double[she.length - evenNumberCount];
//
//        int evenNumberLastIndex = evenNumberArray.length -1;
//        int oddNumberLastIndex = oddNumberArray.length -1;
//
//        for (int i = 0; i < evenNumberArray.length; i++){
//            if (she[i] % 2 == 0){
//                evenNumberArray[evenNumberLastIndex] = she[i];
//                --evenNumberLastIndex;
//            }else {
//                if (oddNumberLastIndex > 0){
//                    oddNumberArray[oddNumberLastIndex] = she[i];
//                    --oddNumberLastIndex;
//                }
//            }
//        }
//        for (int i = 0; i < evenNumberArray.length; i++){
//            System.out.println("Even Number Item " + evenNumberArray[i]);
//        }
//        System.out.println("*********************************************");
//        for (int i = 0; i < oddNumberArray.length; i++){
//            System.out.println("Odd Number Item " + oddNumberArray[i]);
//        }


//////      Credit

//        Scanner he = new Scanner(System.in);
//        int numberOfSubject = 0;
//        double totalMarks = 0;
//        double totalCredit = 0;
//        int passedInCredit = 0;
//        double halfCredit = numberOfSubject / 2;
//
//        System.out.println("Enter Number Of Subject ");
//        numberOfSubject = he.nextInt();
//
//        int marks [] = new int[numberOfSubject];
//        int credit [] = new int [numberOfSubject];
//
//        for (int i = 0; i < numberOfSubject; i++){
//            System.out.println("Enter Marks Of Subject " + (i + 1));
//            marks[i] = he.nextInt();
//
//            System.out.println("Enter Credit Of Subject " + (i + 1));
//            credit[i] = he.nextInt();
//
//            totalCredit += credit[i];
//            totalMarks += credit[i] * marks[i];
//
//            if (marks[i] > 40){
//                ++passedInCredit;
//            }
//        }
//        System.out.println("Total Marks " + totalMarks);
//        System.out.println("Percentage " + totalMarks / numberOfSubject);
//        System.out.println("Total Credit " + totalCredit);
//        System.out.println("Total Passed In Subject " + passedInCredit);
//        System.out.println("Total Failed In Subject " + (numberOfSubject - passedInCredit));
//        if (passedInCredit > halfCredit){
//            System.out.println("Student Is Passed ");
//        }else {
//            System.out.println("Student Is Failed ");
//        }
//        for (int i = 0; i < credit.length; i++){
//            System.out.println("Number In Each Subject " + (i + 1) + " " + credit[i] * marks[i]);
//        }
//        for (int i = 0; i < credit.length; i++){
//            System.out.println("Number For Subject " + (i + 1) + " Credit " + credit[i] + " Marks " + marks[i]);
//        }




//////          Random Calculator
        Random random = new Random();
        boolean repeat = true;
        do {
            int question = 3;
            int  systemRuselt = 0;
            String stringOperator = " ";
            int correcteAnswer = 0;
            int wrongAnswer = 0;

            String myQuestion [] = new String[question];
            ArrayList<String> correcteAnswerArrayList = new ArrayList<>();
            ArrayList<String> wrongAnswerArrayList = new ArrayList<>();


        for (int i = 0; i < question; i++) {

            int firstNumber = random.nextInt(10) + 1;
            System.out.println("First Number " + firstNumber);

            int secondNumber = random.nextInt(10) + 1;
            System.out.println("Second Number " + secondNumber);

            int operator = random.nextInt(4) + 1;


            switch (operator) {
                case 1:
                    systemRuselt = (firstNumber + secondNumber);
                    stringOperator = " + ";
                    break;
                case 2:
                    systemRuselt = (firstNumber - secondNumber);
                    stringOperator = " - ";
                    break;
                case 3:
                    systemRuselt = (firstNumber * secondNumber);
                    stringOperator = " * ";
                    break;
                case 4:
                    systemRuselt = (firstNumber / secondNumber);
                    stringOperator = " / ";
                    break;
            }
            System.out.println("          " + stringOperator);



            System.out.println("Enter Your Answer ");
            int answer = new Scanner(System.in).nextInt();

            String totalQuestion = firstNumber + " " + stringOperator + " " + secondNumber + " User Answer " + answer + " Right Answer " + systemRuselt;
            myQuestion [i] = totalQuestion;

            if (answer == systemRuselt) {
                System.out.println(" Good ");
                correcteAnswerArrayList.add(totalQuestion);
                ++correcteAnswer;
            } else {
                System.out.println("You Type Wrong Value ");
                System.out.println("Right Answer " + systemRuselt);
                wrongAnswerArrayList.add(totalQuestion);
                ++wrongAnswer;

            }
        }
            System.out.println("Total Correcte Answer " + correcteAnswer);
            System.out.println("Total Wrong Answer " + wrongAnswer);

            System.out.println("****************** Question Deatils *************" );

            for (int i = 0; i < question; i++){
                System.out.println("Question Deatils " + myQuestion[i]);
            }
            System.out.println("************** Correcte Answer ******************");
            for (String jj: correcteAnswerArrayList){
                System.out.println("Correcte Answer " + jj);
            }
            System.out.println("************** Wrong Answer ********************");
            for (String jj: wrongAnswerArrayList){
                System.out.println("Wrong Answer " + jj);
            }

            System.out.println("Do You Want Excute Again (Yes / No) ? ");
            String yesOrNo = new Scanner(System.in).next();
            if (yesOrNo.equals("yes")){
                repeat = true;
            }else {
                repeat = false;
            }
        }while (repeat) ;










































    }
}
