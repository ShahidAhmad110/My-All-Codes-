package calculator;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class RandomMathQuestionsLoopWithArrayList {
    public static void main(String[] args) {
//
//        Random random = new Random();
//        String stringOperator = "";
//        int systemRuselt = 0;
//        int totalQuestion = 4;
//        int totalAnswer = 0;
//        int totalCorrectAnswers = 0;
//        int totalWrongAnswers = 0;
//        boolean repeatAgain = true;
//        String stringRuselt = "";
//
//        String myQuestion[] = new String[totalQuestion];
//        ArrayList<String> correctAnsweredQuestionsArrayList = new ArrayList<>();
//        ArrayList<String> wrongAnsweredQuestionsArrayList = new ArrayList<>();
//
//
//        do {
//
//            for (int i = 0; i < totalQuestion; i++) {
//                System.out.println("Question Number " + (i + 1));
//
//                int firstNumber = random.nextInt(10) + 1;
//                System.out.println("First Number " + firstNumber);
//
//                int secondNumber = random.nextInt(10) + 1;
//                System.out.println("Second Number " + secondNumber);
//
//                int operator = random.nextInt(4) + 1;
//
//                switch (operator) {
//                    case 1:
//                        systemRuselt = firstNumber + secondNumber;
//                        stringOperator = "+";
//                        break;
//                    case 2:
//                        systemRuselt = firstNumber - secondNumber;
//                        stringOperator = "-";
//                        break;
//                    case 3:
//                        systemRuselt = firstNumber * secondNumber;
//                        stringOperator = "*";
//                        break;
//                    case 4:
//                        systemRuselt = firstNumber / secondNumber;
//                        stringOperator = "/";
//                        break;
//                }
//
//                System.out.println("Operator " + stringOperator);
//
//                System.out.println("Enter Your Answer ");
//                int answer = new Scanner(System.in).nextInt();
//
//                String question = firstNumber + " " + stringOperator + " " + secondNumber + " Your Answer " + answer + " Right Answer " + systemRuselt;
//                myQuestion[i] = question;
//
//                if (systemRuselt == answer) {
//                    System.out.println("Good");
//                    correctAnsweredQuestionsArrayList.add(question);
//                    ++totalCorrectAnswers;
//                } else {
//                    System.out.println("You Type Wrong Value ");
//                    System.out.println("Result = " + systemRuselt);
//                    wrongAnsweredQuestionsArrayList.add(question);
//                    ++totalWrongAnswers;
//                }
//            }
//             totalAnswer = totalCorrectAnswers + totalWrongAnswers;
//
//            System.out.println("Total Answer " + totalAnswer);
//            System.out.println("Total correct Answer " + (totalAnswer - totalWrongAnswers));
//            System.out.println("Total Wrong Answer " + totalWrongAnswers);
//
//            System.out.println("******************************* All Questions **************************");
//            for (int i = 0; i < myQuestion.length; i++) {
//                System.out.println("Answer Detail " + myQuestion[i]);
//            }
//
//            System.out.println("******************************** Correct Answers **************************");
////            for (int i = 0; i < correctAnsweredQuestionsArrayList.size(); i++)
//            for(String qs: correctAnsweredQuestionsArrayList){ //enhanced for loop / foreach loop
//                System.out.println("Answer: " + qs);
//            }
//
//
//            System.out.println("******************************** Wrong Answers **************************");
////            for (int i = 0; i < wrongAnsweredQuestionsArrayList.size(); i++)
//            for(String qs: wrongAnsweredQuestionsArrayList){ //enhanced for loop / foreach loop
//                System.out.println("Answer: " + qs);
//            }
//
//            System.out.println("Do you Want to Excute Again Yes / No  ?");
//            String yesOrno = new Scanner(System.in).nextLine();
//            if (yesOrno.equals("yes")) {
//                repeatAgain = true;
//            } else {
//                repeatAgain = false;
//            }
//        } while (repeatAgain);
//    }
//}
//
//














        Random random = new Random();
        int systemRuselt = 0;
        String stringOperator = "";
        int createAnswer = 0;
        int wrongAnswer = 0;
        int totalAnswer = 0;
        int totalQuestions = 3;
        int allSystemRuselt = systemRuselt;
        boolean repeat = true;

        String myQuation[] = new String[totalQuestions];
        ArrayList<String>correctAnsweredQuestionArrayListArrayList = new ArrayList<>();
        ArrayList<String>wrongAnsweredQuestionArrayListArrayList = new ArrayList<>();



        do {
            for (int i = 0; i < totalQuestions; i++) {
                System.out.println("Quation Number" + " " + (i + 1));


                int firstNumber = random.nextInt(10) + 1;
                System.out.println("First Numbers: " + firstNumber);

                int secondNumber = random.nextInt(10) + 1;
                System.out.println("Second Number: " + secondNumber);

                int operator = random.nextInt(4) + 1;


                switch (operator) {
                    case 1:
                        systemRuselt = firstNumber + secondNumber;
                        stringOperator = "+";
                        break;
                    case 2:
                        systemRuselt = firstNumber - secondNumber;
                        stringOperator = "-";
                        break;
                    case 3:
                        systemRuselt = firstNumber * secondNumber;
                        stringOperator = "*";
                        break;
                    case 4:
                        systemRuselt = firstNumber / secondNumber;
                        stringOperator = "/";
                        break;
                }

                System.out.println("Operator " + stringOperator);

                System.out.println("Enter you answer ");
                int answer = new Scanner(System.in).nextInt();

                String question = firstNumber + " " + stringOperator +  "  " + secondNumber + " = " + " Your Answer " + answer + " Right Answer " + systemRuselt ;
                myQuation[i] = question;


                if (answer == systemRuselt) {
                    System.out.println("Good");
                    correctAnsweredQuestionArrayListArrayList.add(question);
                    ++createAnswer;
                } else {
                    System.out.println("You Typeed Wrong Value ");
                    System.out.println("Ruselt " + systemRuselt);
                    wrongAnsweredQuestionArrayListArrayList.add(question);
                    ++wrongAnswer;
                }
                totalAnswer = (createAnswer + wrongAnswer);
            }

            System.out.println("Total Create Answer = " + createAnswer);
            System.out.println("Total Wront Answer = " + (totalAnswer - createAnswer));


            System.out.println("*************************** Total Answer *******************************");
            for (int i = 0; i < myQuation.length; i++) {
                System.out.println("Total Answer = " + myQuation[i]);
            }
            System.out.println("************************** Correct Answer *******************************");
            for (String qs: correctAnsweredQuestionArrayListArrayList){
                System.out.println("Answer " + qs);
            }
            System.out.println("************************ Wrong Answer *************************************");
            for (String qs: wrongAnsweredQuestionArrayListArrayList){
                System.out.println("Answer " + qs);
            }

            System.out.println("Do YOu Want to Excute Again Yes / No  ?");
            String yesorNo = new Scanner(System.in).nextLine();
            if (yesorNo.equals("yes")) {
                repeat = true;
            } else {
                repeat = false;
            }
        }while (repeat) ;
    }
}

