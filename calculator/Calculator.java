package calculator;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

//        Randon Calculator
        Scanner my = new Scanner(System.in);
        double fristNumber = 0;
        double secandNumber = 0;

        System.out.println("Enter Farist Number ");
        fristNumber = my.nextDouble();

        System.out.println("Enter Secand Number ");
        secandNumber = my.nextDouble();

        System.out.println("Enter Operator ");
        String operator = new Scanner(System.in).nextLine();

        if ( !(operator.equals("+") || operator.equals("-") || operator.equals("/") || operator.equals("*"))) {
            System.out.println("You Enter Wrong Operator");
        }


        if (operator.equals("+")){
            System.out.println(fristNumber + secandNumber);
        }
        else if(operator.equals("-")){
            System.out.println(fristNumber - secandNumber);
        }
        else if (operator.equals("/")){
            System.out.println(fristNumber / secandNumber);
        }
        else if (operator.equals("*")){
            System.out.println(fristNumber * secandNumber);
        }else {
            System.out.println("You Enter Wrong Operator");
        }


    }
}
