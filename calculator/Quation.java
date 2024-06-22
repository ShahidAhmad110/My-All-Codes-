package calculator;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Quation {
    public static void main(String[] args) {

        Random random = new Random();
        boolean repeatAgain = true;

        do {
            String stringOperator = "";
            int systemRuselt = 0;
            int totalQuestion = 4;
            int totalAnswer = 0;
            int correctAnswer = 0;
            int wrongAnswer = 0;

            EncapsulationInQuestion myQuestion[] = new EncapsulationInQuestion[totalQuestion];
            ArrayList<EncapsulationInQuestion>correctAnswerQuestionArraryList = new ArrayList<>();
            ArrayList<EncapsulationInQuestion>wrongAnswerQuestionArraryList = new ArrayList<>();

            for (int i = 0; i < totalQuestion; i++) {
                System.out.println("Question Number " + (i + 1));

                int firstNumber = random.nextInt(10) + 1;
                System.out.println("First Number " + firstNumber);

                int secondNumber = random.nextInt(10) + 1;
                System.out.println("Second Number " + secondNumber);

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

                System.out.println("Enter Your Answer ");
                int answer = new Scanner(System.in).nextInt();
                EncapsulationInQuestion object = new EncapsulationInQuestion(firstNumber , secondNumber , stringOperator , answer , systemRuselt);

//                object.firstNumber = firstNumber;
//                object.operator = stringOperator;
//                object.secondNumber = secondNumber;
//                object.answer = answer;
//                object.systemRueslt = systemRuselt;

                object.setFirstNumber(firstNumber);
                object.setOperator(stringOperator);
                object.setSecondNumber(secondNumber);
                object.setAnswer(answer);
                object.setSystemRueslt(systemRuselt);



//              String Question = firstNumber + " " + stringOperator + " " + secondNumber + " Your Answer " + answer + " Right Answer " + systemRuselt;
                myQuestion[i] = object;

                if (systemRuselt == answer) {
                    System.out.println("Good");
                    correctAnswerQuestionArraryList.add(object);
                    ++correctAnswer;
                } else {
                    System.out.println("You Type Wrong Value ");
                    System.out.println("Ruselt = " + systemRuselt);
                    wrongAnswerQuestionArraryList.add(object);
                    ++wrongAnswer;
                }
            }
             totalAnswer = correctAnswer + wrongAnswer;

            System.out.println("Total Answer " + totalAnswer);
            System.out.println("Total create Answer " + (totalAnswer - wrongAnswer));
            System.out.println("Total Wrong Answer " + wrongAnswer);
            System.out.println("*********** Total Answer Details *************");
            for (int i = 0; i < myQuestion.length; i++) {
                System.out.println("Answer Detail " + myQuestion[i].getFirstNumber() + " " + myQuestion[i].getOperator() +" " + myQuestion[i].getSecondNumber() + " User Answer " + myQuestion[i].getAnswer() + " Right Answer " + myQuestion[i].getSystemRueslt() );
            }
            System.out.println("********** Correct Answer ************");
            for (EncapsulationInQuestion qs:correctAnswerQuestionArraryList){
                System.out.println("Answer " + qs.getFirstNumber() + " " +qs.getOperator() +" " + qs.getSecondNumber() + " User Answer " + qs.getAnswer() + " Right Answer " + qs.getSystemRueslt());
            }
            System.out.println("********Wrong Answer ***********");
            for (EncapsulationInQuestion qs:wrongAnswerQuestionArraryList){
                System.out.println("Answer " + qs.getFirstNumber() + " " +qs.getOperator() +" " + qs.getSecondNumber() + " User Answer " + qs.getAnswer() + " Right Answer " + qs.getSystemRueslt());
            }
            System.out.println("Do you Want to Excute Again Yes / No  ?");
            String yesOrno = new Scanner(System.in).nextLine();
            if (yesOrno.equals("yes")) {
                repeatAgain = true;
            } else {
                repeatAgain = false;
            }
        } while (repeatAgain);
    }
}















//
//        Random random = new Random();
//        int systemRuselt = 0;
//        String stringOperator = "";
//        int createAnswer = 0;
//        int wrongAnswer = 0;
//        int totalAnswer = 0;
//        int totalQuestions = 3;
//        int allSystemRuselt = systemRuselt;
//        boolean repeat = true;
//
//        String myQuation[] = new String[totalQuestions];
//
//        do {
//            for (int i = 0; i < totalQuestions; i++) {
//                System.out.println("Quation Number" + " " + (i + 1));
//
//
//                int firstNumber = random.nextInt(10) + 1;
//                System.out.println("First Numbers: " + firstNumber);
//
//                int secondNumber = random.nextInt(10) + 1;
//                System.out.println("Second Number: " + secondNumber);
//
//                int operator = random.nextInt(4) + 1;
//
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
//                System.out.println("Enter you answer ");
//                int answer = new Scanner(System.in).nextInt();
//
//                myQuation[i] = firstNumber + " " + stringOperator +  "  " + secondNumber + " = " + " Your Answer " + answer + " Right Answer " + systemRuselt ;
//
//                if (answer == systemRuselt) {
//                    System.out.println("Good");
//                    ++createAnswer;
//                } else {
//                    System.out.println("You Typeed Wrong Value ");
//                    System.out.println("Ruselt " + systemRuselt);
//                    ++wrongAnswer;
//                }
//                totalAnswer = (createAnswer + wrongAnswer);
//            }
//
//            System.out.println("Total Create Answer = " + createAnswer);
//            System.out.println("Total Wront Answer = " + (totalAnswer - createAnswer));
//
//            for (int i = 0; i < myQuation.length; i++){
//                System.out.println("Total Answer = " + myQuation[i]);
//            }
//
//
//            System.out.println("Do YOu Want to Excute Again Yes / No  ?");
//            String yesorNo = new Scanner(System.in).nextLine();
//            if (yesorNo.equals("yes")) {
//                repeat = true;
//            } else {
//                repeat = false;
//            }
//        }while (repeat) ;
//    }
//}
//
