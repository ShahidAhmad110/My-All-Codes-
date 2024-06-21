package calculator.oops;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class RandomMathQuestionsLoopWithArrayListAndObject {
    public static void main(String[] args) {

        Random random = new Random();
        String stringOperator = "";
        int systemRuselt = 0;
        int totalQuestion = 4;

        boolean repeatAgain = true;




        do {

            int totalAnswer = 0;
            int totalCorrectAnswers = 0;
            int totalWrongAnswers = 0;

            Question myQuestion[] = new Question[totalQuestion];
            ArrayList<Question> correctAnsweredQuestionsArrayList = new ArrayList<>();
            ArrayList<Question> wrongAnsweredQuestionsArrayList = new ArrayList<>();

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
//                Step 1: when variables are public (not good practic)
//                Question questionObject = new Question();
//                questionObject.firstNumber = firstNumber;
//                questionObject.secondNumber = secondNumber;
//                questionObject.operator = stringOperator;
//                questionObject.userAnswer = answer;
//                questionObject.systemResult = systemRuselt;

//                Step 2: Giving values with constructor (Good Approach)
                Question questionObject = new Question(firstNumber, secondNumber, stringOperator, answer, systemRuselt);

//                Step 3: giving values with setters (Good Approach)
                System.out.println(".........................Creating Object...................");
//                Question questionObject = new Question();
//                questionObject.setFirstNumber(firstNumber);
//                questionObject.setSecondNumber(secondNumber);
//                questionObject.setOperator(stringOperator);
//                questionObject.setUserAnswer(answer);
//                questionObject.setSystemResult(systemRuselt);
////

//                String question = firstNumber + " " + stringOperator + " " + secondNumber + " Your Answer " + answer + " Right Answer " + systemRuselt;
                myQuestion[i] = questionObject;

                if (systemRuselt == answer) {
                    System.out.println("Good");
                    correctAnsweredQuestionsArrayList.add(questionObject);
                    ++totalCorrectAnswers;
                } else {
                    System.out.println("You Type Wrong Value ");
                    System.out.println("Result = " + systemRuselt);
                    wrongAnsweredQuestionsArrayList.add(questionObject);
                    ++totalWrongAnswers;
                }
            }
             totalAnswer = totalCorrectAnswers + totalWrongAnswers;

            System.out.println("Total Answer " + totalAnswer);
            System.out.println("Total correct Answer " + (totalAnswer - totalWrongAnswers));
            System.out.println("Total Wrong Answer " + totalWrongAnswers);

            System.out.println("******************************* All Questions **************************");
            for (int i = 0; i < myQuestion.length; i++) {
                System.out.println("Answer Detail " +  myQuestion[i].getFirstNumber() + "" + myQuestion[i].getOperator() + "" + myQuestion[i].getSecondNumber() + " Your Answer " + myQuestion[i].getUserAnswer() + " Right Answer " + myQuestion[i].getSystemResult());
            }

            System.out.println("******************************** Correct Answers **************************");
//            for (int i = 0; i < correctAnsweredQuestionsArrayList.size(); i++)
            for(Question qs: correctAnsweredQuestionsArrayList){ //enhanced for loop / foreach loop
                System.out.println("Answer: " + qs.getFirstNumber() + "" + qs.getOperator() + "" + qs.getSecondNumber() + " Your Typed Answer " + qs.getUserAnswer() + " The Right Answer " + qs.getSystemResult());
            }


            System.out.println("******************************** Wrong Answers **************************");
//            for (int i = 0; i < wrongAnsweredQuestionsArrayList.size(); i++)
            for(Question qs: wrongAnsweredQuestionsArrayList){ //enhanced for loop / foreach loop
                System.out.println("Answer: " + qs.getFirstNumber() + "" + qs.getOperator() + "" + qs.getSecondNumber() + " Typed Answer " + qs.getUserAnswer() + " Right Answer " + qs.getSystemResult());
            }

            System.out.println("************************* Object Printing ***************************8");
            for(Question qs: wrongAnsweredQuestionsArrayList){ //enhanced for loop / foreach loop
                System.out.println("Answer: " + qs);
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



