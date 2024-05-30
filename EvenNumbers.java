import java.util.Scanner;

public class EvenNumbers {

    public static void main(String[] args) {

//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter target number:");
//        int targetNumber = scanner.nextInt();
//
//        int arraySize =  targetNumber / 2;
//        int arrayLastIndex = arraySize - 1;
//        int evenNumbers [] = new int[arraySize];
//
//
//        System.out.println("Array Size = " + evenNumbers.length);
//        for (int i = 1; i <= targetNumber; i++){
//            if(i % 2 == 0){
//                evenNumbers[arrayLastIndex] = i; //inserting value into array
////                System.out.println("Index = " + (arrayLastIndex) + " Value: " + evenNumbers[arrayLastIndex] );
//                --arrayLastIndex;
//
//            }else{
//                System.out.println(" Ignored:  " + i);
//            }
//        }
//        System.out.println("*********************Printing*****************************");
//        for (int i = 0; i < evenNumbers.length; i++)
//            System.out.println("Index = " + i + ", 10 * Value = " + evenNumbers[i] + "  = "   + (10 * evenNumbers[i]) ); // getting value from array
//
//       Scanner he = new Scanner(System.in);
//       int targetNumber = 0;
//        System.out.println("Enter Target Number ");
//        targetNumber = he.nextInt();
//
//        int arraySize = targetNumber/2;
//        int arrayLastIndex = arraySize -1;
//        int evenNumber [] = new int[arraySize];
//
//        for (int i = 0; i < targetNumber; i++){
//            if (i % 2 == 0){
//                evenNumber[arrayLastIndex] = i;
//                --arrayLastIndex;
//            }
//        }
//        for (int i = 0; i < evenNumber.length; i++ ){
//            System.out.println(evenNumber[i]);
//        }
//
//      Even Numbers

        Scanner he = new Scanner(System.in);
        System.out.println("Enter Target Number ");
        int targetNumber = he.nextInt();

        int arraySize = targetNumber /2;

        int evenNuber = arraySize -1;


        int evenNumberArray [] = new int[arraySize];


        for (int i = 0; i < evenNumberArray.length; i++){
            if (i % 2 == 0){
                evenNumberArray[evenNuber] = i;
                --evenNuber;
            }
        }
        for (int i = 0; i < evenNumberArray.length; i++){
            System.out.println("All Even Number " + evenNumberArray[i]);
        }
    }
}
