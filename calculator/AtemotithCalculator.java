package calculator;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class AtemotithCalculator {
    public static void main(String[] args) {


//        Random random = new Random();
//        boolean repeat = true;
//        int totalQuestion = 3;
//
//
//        do {
//
//            int totalAnswer = 0;
//            int wrongAnswer = 0;
//            int correctAnswer = 0;
//
//            Question showQuestion [] = new Question[totalQuestion];
//            ArrayList<Question>correctAnswerQuestionArrayList = new ArrayList<>();
//            ArrayList<Question>wrongAnswerQuestionArrayList = new ArrayList<>();
//
//
//            for (int i = 0; i < totalQuestion; i++) {
//                System.out.println("Question Number " +(i + 1));
//
//                int firstNumber = random.nextInt(10) + 1;
//                System.out.println("First Numbers: " + firstNumber);
//
//                int secondNumber = random.nextInt(10) + 1;
//                System.out.println("Second Number: " + secondNumber);
//
//                int operator = random.nextInt(4) + 1;
//
//                int systemRuselt = 0;
//                String stringOperator = "";
//
//                if (operator == 1) {
//                    systemRuselt = (firstNumber + secondNumber);
//                    stringOperator = "+";
//                } else if (operator == 2) {
//                    systemRuselt = (firstNumber - secondNumber);
//                    stringOperator = "-";
//                } else if (operator == 3) {
//                    systemRuselt = (firstNumber * secondNumber);
//                    stringOperator = "*";
//                } else if (operator == 4) {
//                    systemRuselt = (firstNumber / secondNumber);
//                    stringOperator = "/";
//                }
//                System.out.println("Operator: " + stringOperator);
//
//                System.out.println("Enter Your Answer: ");
//                int answer = new Scanner(System.in).nextInt();
//                Question question = new Question(firstNumber , secondNumber, stringOperator , answer , systemRuselt );
////                question.setFirstNumber(firstNumber);
////                question.setOperator(stringOperator);
////                question.setSecondNumber(secondNumber);
////                question.setAnswer(answer);
////                question.setSystemRuselt(systemRuselt);
//
//
////                String question = firstNumber + " " + stringOperator + " " + secondNumber + " Uesr Answer " + answer + " Rueslt " + systemRuselt;
//                showQuestion [i] = question;
//
//                if (systemRuselt == answer) {
//                    System.out.println("Good");
//                    correctAnswerQuestionArrayList.add(question);
//                    ++correctAnswer;
//                } else {
//                    System.out.println("You Type Wrong Value ");
//                    System.out.println("Ruselt = " + systemRuselt);
//                    wrongAnswerQuestionArrayList.add(question);
//                    ++wrongAnswer;
//                }
//            }
//            totalAnswer = correctAnswer + wrongAnswer;
//            System.out.println("Total Correct Answer " + (totalAnswer - wrongAnswer));
//            System.out.println("Total Wrong Answer " + wrongAnswer);
//
//            System.out.println("******* All Detail *******");
//
//            for (int i = 0; i < showQuestion.length; i++){
//                System.out.println("Detail All Question " +
//                        showQuestion[i].getFirstNumber() + " " + showQuestion[i].getOperator()+ " " + showQuestion[i].getSecondNumber() + " User Answer " + showQuestion[i].getAnswer()+ " Right Answer " + showQuestion[i].getSystemRuselt());
//            }
//            System.out.println("*********** Correct Question Detail ************");
//            for (Question qs:correctAnswerQuestionArrayList){
//                System.out.println("Answer " + qs.getFirstNumber() + " " + qs.getOperator() + " " + qs.getSecondNumber() + " User Answer " + qs.getAnswer() + " Right Answer " + qs.getSystemRuselt() );
//            }
//            System.out.println("******* Wrong Question Detail ***********");
//
//            for (Question qs: wrongAnswerQuestionArrayList){
//                System.out.println("Answer " + qs.getFirstNumber() + " " + qs.getOperator() + " " + qs.getSecondNumber() + " User Answer " + qs.getAnswer() + " Right Answer " + qs.getSystemRuselt());
//            }
//
//
//
//            System.out.println("Do You Want to Excute Yes/No ?");
//            String my = new Scanner(System.in).nextLine();
//            if (my.equals("yes")) {
//                repeat = true;
//            } else {
//                repeat = false;
//            }
//        }while (repeat) ;
//    }
//    }

//          Calculator Game 1 Step
        Random random = new Random();
        boolean repeat = true;

        do {
            int correctAnswer = 0;
            int wrongAnswer = 0;
            int totalAnswer = 0;
            int totalQuestion = 2;
            int systemRuselt = 0;
            String stringOperator = "";

            String myQuestion[] = new String[totalQuestion];
            ArrayList<String> correctAnsweredQuestionArrayList = new ArrayList<>();
            ArrayList<String> wrongAnsweredQuestionArrayList = new ArrayList<>();

            for (int i = 0; i < totalQuestion; i++) {
                System.out.println("Question Number: ");


                int firstNumber = random.nextInt(10) + 1;
                System.out.println("First Number " + firstNumber);

                int secondNumber = random.nextInt(10) + 1;
                System.out.println("Second Number " + secondNumber);

                int operator = random.nextInt(4) + 1;

//                  Calculator Game 2 Step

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

                String question = firstNumber + " " + stringOperator + " " + secondNumber + " " + " User Answer " + answer + " Right Answer " + systemRuselt;
                myQuestion[i] = question;

//                  Calculator Game 3 Step

                if (answer == systemRuselt) {
                    System.out.println("Good");
                    correctAnsweredQuestionArrayList.add(question);
                    ++correctAnswer;
                } else {
                    System.out.println("You Typeed Wrong Value ");
                    System.out.println("Ruselt " + systemRuselt);
                    wrongAnsweredQuestionArrayList.add(question);
                    ++wrongAnswer;
                }
            }
            totalAnswer = correctAnswer + wrongAnswer;
            System.out.println("Total Correct Answer " + (totalAnswer - wrongAnswer));
            System.out.println("Total Wrong Answer " + wrongAnswer);

            System.out.println("***************************");
            for (int i = 0; i < totalQuestion; i++) {
                System.out.println("Question Detail " + myQuestion[i]);
            }
            System.out.println("******** Correct Answer ******************");
            for (String qs : correctAnsweredQuestionArrayList) {
                System.out.println("Answer = " + qs);
            }
            System.out.println("*********** Wrong Answer **************");
            for (String qs : wrongAnsweredQuestionArrayList) {
                System.out.println("Answer = " + qs);
            }
            System.out.println("Do You Want to Excute Again Yes / No ?");
            String khan = new Scanner(System.in).nextLine();
            if (khan.equals("yes")) {
                repeat = true;
            } else {
                repeat = false;
            }
        } while (repeat);


    }
}





