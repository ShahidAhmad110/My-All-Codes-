import java.util.Scanner;

public class Exception {
    public static void main(String[] args) {

//        int evenNumberCount = 0;
//
//        int me[] = new int[]{4, 34, 65, 56, 45, 34, 98, 78, 77, 64, 43, 2, 1, 3, 5, 7, 9};
//        System.out.println("Array = " + me.length);
//
//        for (int i = 0; i < me.length; i++) {
//            if (i % 2 == 0) {
//                ++evenNumberCount;
//            }
//        }
//        int evenNumber[] = new int[evenNumberCount];
//        int oddNumber[] = new int[me.length - evenNumberCount];
//
//        int evenNumberLastIndex = evenNumber.length - 1;
//        int oddNumberLastIndex = oddNumber.length - 1;
//
//        for (int i = 0; i < me.length; i++) {
//            if (me[i] % 2 == 0) {
//                evenNumber[evenNumberLastIndex] = me[i];
//                --evenNumberLastIndex;
//            } else {
//                if (oddNumberLastIndex > 0) {
//                    oddNumber[evenNumberLastIndex] = me[i];
//                    --oddNumberLastIndex;
//
//                }
//            }
//        }
//        for (int i = 0; i < evenNumber.length; i++) {
//            System.out.println("Even Number Size " + evenNumber[i]);
//        }
//        System.out.println("******************************************");
//        for (int i = 0; i < oddNumber.length; i++){
//            System.out.println("Odd Number Size " + oddNumber[i]);
//        }



//     Difference Between  Given  Odd and Even Number
        int evenNumberCount = 0;
        int she [] = new int[] {7,5,4,3,2,1,6,9,8};
        System.out.println("Array = " + she.length);
        for (int i = 0; i < she.length; i++){
            if (i % 2 == 0){
                ++evenNumberCount;
            }
        }
        int evenNumberArray [] = new int[evenNumberCount];
        int oddNumberArray [] = new int[she.length - evenNumberCount];

        int evenNumberLastIndex = evenNumberArray.length -1;
        int oddNumberLastIndex = oddNumberArray.length -1;

        for (int i = 0; i < evenNumberArray.length; i++){
            if (she[i] % 2 == 0){
                evenNumberArray[evenNumberLastIndex] = she[i];
                --evenNumberLastIndex;
            }else {
                if (oddNumberLastIndex > 0){
                    oddNumberArray[oddNumberLastIndex] = she[i];
                    --oddNumberLastIndex;
                }
            }
        }
        for (int i = 0; i < evenNumberArray.length; i++){
            System.out.println("Even Number Item " + evenNumberArray[i]);
        }
        System.out.println("****************************************");
        for (int i = 0; i < oddNumberArray.length; i++){
            System.out.println("Odd Number Item " + oddNumberArray[i]);
        }








    }
}


//
////        1. Step: Count Even/Odd Number
//int evenNumberCount = 0;
//
//int me[] = new int[]{34, 435, 46, 575, 575, 57, 56,87,67,90 ,56};
//        System.out.println("Array = " + me.length );
//
//       for (int i = 0; i < me.length; i++){
//        if (i % 2 == 0){
//        ++evenNumberCount;
//           }
//                   }
//
////       2. Step: Declare Array for even and odd numbers
//int evenNumbers [] = new int[evenNumberCount];
//int oddNumbers [] = new int[ me.length - evenNumberCount ];
//
//
//        System.out.println("Even Numbers Size = " + evenNumbers.length);
//        System.out.println("Odd Numbers Size = " + oddNumbers.length);
//
////        3. Step: put values into arrays
//int evenNumberLastIndex = evenNumbers.length -1;
//int oddNumberLastIndex = oddNumbers.length -1;
//
//        for (int i = 0; i < me.length; i++){
//        if (me[i] % 2 == 0) {
//evenNumbers [evenNumberLastIndex] = me[i];
//        --evenNumberLastIndex;
//            }else {
//                    if(oddNumberLastIndex > 0) {
//oddNumbers[oddNumberLastIndex] = me[i];
//        --oddNumberLastIndex;
//                }
//                        }
//                        }
//
////        4. Step: Get values from arrays
//                        for (int i = 0; i < evenNumbers.length; i++){
//        System.out.println("Array Even Number = " + evenNumbers[i]);
//        }
//                for (int i = 0; i < oddNumbers.length; i++){
//        System.out.println("Array Odd Number = " + oddNumbers[i]);
//        }