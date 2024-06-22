package calculator;

import java.util.Random;

public class MyRandom {
    public static void main(String[] args) {

        Random random = new Random();

        int firstNumber = 0;
        int secondNumber = 0;
        int operator = 0;

        firstNumber = random.nextInt(50) + 1;
        System.out.println("First Number " + firstNumber);

        secondNumber = random.nextInt(50) +1;
        System.out.println("Second Number " + secondNumber);

        operator = random.nextInt(4) + 1;
        System.out.println("Operator " + operator);

        if (operator == 1){
            System.out.println("Add " + (firstNumber + secondNumber));
        }
        else if (operator == 2){
            System.out.println("Sub " + (firstNumber - secondNumber));
        }else if (operator == 3){
            System.out.println("Mul " + ( firstNumber * secondNumber));
        }
        else if (operator == 4){
            System.out.println("Div " + (firstNumber / secondNumber));
        }


    }
}































//
//        Random random = new Random();
//
//        int firstNumber = 0;
//        int secondNumber = 0;
//        int operator = 0;
//
//
//         firstNumber = random.nextInt(100) +1;
//        System.out.println(" " + firstNumber);
//
//        secondNumber = random.nextInt(100) +1;
//        System.out.println(" " + secondNumber );
//
//        operator = random.nextInt(4) + 1;
//        System.out.println(" " + operator);
//
//        if (operator == 1){
//            System.out.println("Addition " + (firstNumber + secondNumber));
//        }else if (operator == 2){
//            System.out.println("Subtrcation " + (firstNumber - secondNumber));
//        }else if (operator == 3){
//            System.out.println("Multiplition " + (firstNumber  * secondNumber));
//        }else if (operator == 4){
//            System.out.println("Divition " + ( firstNumber / secondNumber));
//        }
//
