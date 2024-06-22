package calculator;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class MyCalculator {
    public static void main(String[] args) {


        Random random = new Random();
        boolean repeat = true;

        do {
            int correctAnswer = 0;
            int wrongAnswer = 0;
            int totalAnswer = 0;
            int totalQuestion = 2;
            int systemRuselt = 0;
            String stringOperator = "";

            Encapsulation myQuestion [] = new Encapsulation[totalQuestion];
            ArrayList<Encapsulation> correctAnsweredQuestionArrayList = new ArrayList<>();
            ArrayList<Encapsulation>wrongAnsweredQuestionArrayList = new ArrayList<>();

            for (int i = 0; i < totalQuestion; i++) {
                System.out.println("Question Number: ");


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

                System.out.println("Enter you answer ");
                int answer = new Scanner(System.in).nextInt();
//                var myCalculator = new Encapsulation();
//                myCalculator.firstNumber = firstNumber;
//                myCalculator.secondNumber= secondNumber;
//                myCalculator.operator = stringOperator;
//                myCalculator.answer = answer;
//                myCalculator.systemRueslt = systemRuselt;



//                Encapsulation myCalculator = new Encapsulation(firstNumber,secondNumber , stringOperator , answer , systemRuselt);
               Encapsulation myCalculator = new Encapsulation();
               myCalculator.setFirstNumber(firstNumber);
               myCalculator.setOperator(stringOperator);
               myCalculator.setSecondNumber(secondNumber);
               myCalculator.setAnswer(answer);
               myCalculator.setSystemRueslt(systemRuselt);

//           String question = firstNumber + " " + stringOperator + " " + secondNumber + " " + " User Answer " + answer + " Right Answer " + systemRuselt;
                myQuestion [i] = myCalculator;

                if (answer == systemRuselt) {
                    System.out.println("Good");
                    correctAnsweredQuestionArrayList.add(myCalculator);
                    ++correctAnswer;
                } else {
                    System.out.println("You Typeed Wrong Value ");
                    System.out.println("Ruselt " + systemRuselt);
                    wrongAnsweredQuestionArrayList.add(myCalculator);
                    ++wrongAnswer;
                }
            }
            totalAnswer = correctAnswer + wrongAnswer;
            System.out.println("Total Correct Answer " + (totalAnswer - wrongAnswer));
            System.out.println("Total Wrong Answer " + wrongAnswer);

            System.out.println("***************************");
            for (int i = 0; i < totalQuestion; i++){
                System.out.println("Question Detail " + myQuestion[i].getFirstNumber() + " " +myQuestion[i].getOperator() + " " + myQuestion[i].getSecondNumber() + " User Answer " + myQuestion[i].getAnswer() + " Right Answer " + myQuestion[i].getSystemRueslt() );
            }
            System.out.println("******** Correct Answer ******************");
            for (Encapsulation qs:correctAnsweredQuestionArrayList){
                System.out.println("Answer = " + qs.getFirstNumber() + " " + qs.getOperator() + " " + qs.getSecondNumber() + " User Answer " + qs.getAnswer() + " Right Answer " + qs.getSystemRueslt());
            }
            System.out.println("*********** Wrong Answer **************");
            for (Encapsulation qs: wrongAnsweredQuestionArrayList){
                System.out.println("Answer = " + qs.getFirstNumber() + " " + qs.getOperator() + " " + qs.getSecondNumber() + " User Answer " + qs.getAnswer() + " Right Answer " + qs.getSystemRueslt());
            }
            System.out.println("Do You Want to Excute Again Yes / No ?");
            String khan = new Scanner(System.in).nextLine();
            if (khan.equals("yes")) {
                repeat = true;
            } else {
                repeat = false;
            }
        }while (repeat) ;
    }
}
