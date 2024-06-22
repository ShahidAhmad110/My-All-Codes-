import java.util.Scanner;

public class Number {
    public static void main(String[] args) {



//        Scanner my = new Scanner(System.in);
//        System.out.println("Enter Target Number ");
//        int targetNumber = my.nextInt();
//
//        int arraySize = targetNumber / 2;
//
//        int evenNumberArray = arraySize -1;
//        int oddNumberArray = arraySize -1;
//
//        double evenNumber [] = new double[arraySize];
//        double oddNumber [] = new double[arraySize];
//
//        for (int i = 0; i < evenNumber.length; i++){
//            if (i % 2 == 0){
//                evenNumber[evenNumberArray] = i;
//                --evenNumberArray;
//            }else {
//                oddNumber[evenNumberArray] = i;
//                --oddNumberArray;
//            }
//        }
//        for (int i = 0; i < evenNumber.length; i++){
//            System.out.println("Even Number Item " + evenNumber[i]);
//        }
//        System.out.println("***************************");
//        for (int i = 0; i < oddNumber.length; i++){
//            System.out.println("Odd Number Item " + oddNumber[i]);
//        }


//       Difference Between Odd and Even Number
       Scanner he = new Scanner(System.in);
        System.out.println("Enter Target Number ");
        int targetNumber = he.nextInt();

        int arraySize = targetNumber /2;

        int evenNumber = arraySize -1;
        int oddNumber = arraySize -1;


        double evenNumberArray [] = new double[arraySize];
        double oddNumberArray [] = new double[arraySize];

        for (int i = 0; i < evenNumberArray.length; i++){
            if (i % 2 == 0){
                evenNumberArray[evenNumber] = i;
                --evenNumber;
            }else {
                oddNumberArray[evenNumber] = i;
                --oddNumber;
            }
        }
        for (int i = 0; i < evenNumberArray.length; i++){
            System.out.println("Even Number Item " + evenNumberArray[i]);
        }
        System.out.println("*******************************");
        for (int i = 0; i < evenNumberArray.length; i++){
            System.out.println("Odd Number Item " + oddNumberArray[i]);
        }

    }
}
























//
//        Scanner my = new Scanner(System.in);
//        System.out.println("Enter Target Number: ");
//        int targetNumber = my.nextInt();
//
//
//        int arraySize = targetNumber / 2;
//
//        int evenNumberArray = arraySize - 1;
//        int oddArrayIndex = arraySize - 1;
//
//        double evenNumber[] = new double[arraySize];
//        double oddNumber[] = new double[arraySize];
//
//
//        System.out.println("Array = " + evenNumber.length);
//        for (int i = 1; i <= targetNumber; i++) {
//            if (i % 2 == 0) {
//                evenNumber[evenNumberArray] = i;
//                --evenNumberArray;
//            } else {
//                oddNumber[oddArrayIndex] = i;
//                --oddArrayIndex;
//            }
//        }
//        for (int i = 0; i < evenNumber.length; i++) {
//            System.out.println("Even Array Item, Index= " + i + ", " + evenNumber[i]);
//        }
//        System.out.println("***********************");
//        for (int i = 0; i < oddNumber.length; i++) {
//            System.out.println("Odd Array Item, Index= " + i + ", " + oddNumber[i]);
//        }
//    }
//}