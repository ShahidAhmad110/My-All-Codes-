package calculator;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class My {
    public static void main(String[] args) {

        Random random = new Random();
        int  systemRuselt = 0;
        String stringOperator = "";
        int  totalQuestion = 4 ;
        int correctAnswer = 0;
        int wrongAnswer = 0;

        int myQuestion [] = new int[totalQuestion];
        ArrayList<String> correctAnswerQuestionArrayList = new ArrayList<>();
        ArrayList<String> wrongAnswerQuestionArrayList = new ArrayList<>();

        for (int i = 0; i < totalQuestion; i++) {
            System.out.println("Question Number " + (i + 1));


            int firstNumber = random.nextInt(10) + 1;
            System.out.println("First Number " + firstNumber);

            int secondNumber = random.nextInt(10) + 1;
            System.out.println("SecondNumber " + secondNumber);

            int operator = random.nextInt(4) + 1;


            switch (operator) {
                case 1:
                    systemRuselt = firstNumber + secondNumber;
                    stringOperator = " + ";
                    break;
                case 2:
                    systemRuselt = firstNumber - secondNumber;
                    stringOperator = " - ";
                    break;
                case 3:
                    systemRuselt = firstNumber * secondNumber;
                    stringOperator = " * ";
                    break;
                default:
                    systemRuselt = firstNumber / secondNumber;
                    stringOperator = " / ";
            }

            System.out.println("Operator " + stringOperator);

            System.out.println("Enter Your Answer ");
            int answer = new Scanner(System.in).nextInt();


            String myQuestions = firstNumber + " " + stringOperator + "  " + secondNumber + "  " + " User Answer " + answer + " Right Answer " + systemRuselt;

            if (answer == systemRuselt) {
                System.out.println("Good");
                ++correctAnswer;
            } else {
                System.out.println("You Entered Wrong Value ");
                System.out.println(systemRuselt);
                ++wrongAnswer;
            }
        }

            System.out.println("*****************************");
            for (int i = 0; i < totalQuestion; i++){

            }

            System.out.println("Total Correct Answer " + correctAnswer);
            System.out.println("Total Wrong Answer " + wrongAnswer);







    }
}
