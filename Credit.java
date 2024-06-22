import java.util.Scanner;

public class Credit {
    public static void main(String[] args) {


//        Scanner my = new Scanner(System.in);
//        double totalCredit = 0;
//        double totalMarks = 0;
//        int numberOfSubject = 0;
//        int passedInCredit = 0;
//        double totalHalfCredit = totalCredit /2;
//
//        System.out.println("Enter Student Name: ");
//        String studentName = new Scanner(System.in).nextLine().toUpperCase();
//        if (!(studentName.length() >= 3 && studentName.length() >= 20)){
//            System.out.println("You Type Wrong Value");
//            System.exit(0);
//        }
//
//        System.out.println("Enter Number Of Subject: ");
//        numberOfSubject = my.nextInt();
//        if (!(numberOfSubject >= 3 && numberOfSubject >= 10)){
//            System.out.println("You Type Wrong Value");
//            System.exit(0);
//        }
//
//        int creditArray [] = new int[numberOfSubject];
//        int marksArray [] = new int[numberOfSubject];
//
//        for (int i = 0; i < numberOfSubject; i++) {
//
//            System.out.println("Enter Marks Of Subject: " + (i + 1));
//            marksArray[i] = my.nextInt();
//            if (!(marksArray[i] >= 0 && marksArray[i] >= 100)){
//                System.out.println("You Type Wrong Value");
//                System.exit(0);
//            }
//
//            System.out.println("Enter Credit Of Subject: " + (i + 1));
//            creditArray[i] = my.nextInt();
//            if (!(creditArray[i] >= 2 && creditArray[i] >= 6)){
//                System.out.println("You Type Wrong Value");
//                System.exit(0);
//            }
//            if (marksArray[i] > 40) {
//                passedInCredit += creditArray[i];
//            }
//
//            totalCredit += creditArray[i];
//            totalMarks += creditArray[i] * marksArray[i];
//        }
//        if (passedInCredit > totalCredit/2){
//            System.out.println(studentName + " Is Passed ");
//        }else {
//            System.out.println(studentName + " Is Failed ");
//        }
//        System.out.println("Total Credit Is " + totalCredit);
//        System.out.println("Total Marks Is " + totalMarks);
//        System.out.println("Percentage Is " + totalMarks / numberOfSubject);
//        System.out.println("Total Failed Subject " + (totalCredit - passedInCredit));
//        System.out.println("Total Passed Subject " + passedInCredit);
//
//
//
//        for (int i = 0; i < creditArray.length; i++){
//            System.out.println("Marks In Each Subject "  + creditArray[i] +  marksArray[i]);
//        }
//        for (int i = 0; i < creditArray.length; i++ ){
//            System.out.println("Your Marks In All Subject " + (i + 1) + " Credit " + creditArray[i] + " Marks " + marksArray[i]);
//        }


//Scanner my = new Scanner(System.in);
//        double total = 0;
//        int passedInCeedit = 0;
//        int subjectNumbers = 0;
//        int totalCredit = 0;
//
//
//        System.out.println("Enter Number Of Subject : ");
//        subjectNumbers = my.nextInt();
//        if (subjectNumbers >= 4  && subjectNumbers <= 10){
//            System.out.println("received right Value for subject numbers: " + subjectNumbers);
//        } else {
//            System.out.println("You entered wrong value.");
//            System.exit(0);
//        }
//
//        System.out.println("Enter Student Name ");
//        String studntName = new Scanner(System.in).nextLine().toUpperCase();
//        if ( !(studntName.length() >=  3 && studntName.length() <= 20)){
//            System.out.println("You Entered Wrong Name ");
//            System.exit(0);
//        }
//
//        int creditsArray [] = new int[subjectNumbers];
//        int marksArray [] = new int[subjectNumbers];
//
//
//        for (int i = 0; i < subjectNumbers; i++) {
//
//            System.out.println("Enter Subject Marks: " + (i + 1));
//            marksArray[i] = my.nextInt();
//            if (marksArray[i] >= 0 && marksArray[i] <= 100) {
//            } else {
//                System.out.println("You entered wrong value");
//                System.exit(0);
//            }
//            System.out.println("Enter Number Of Credit: " + (i + 1));
//            creditsArray[i] = my.nextInt();
//
//            if (creditsArray[i] >= 1 && creditsArray[i] <= 5) {
//            } else {
//                System.out.println("You entered wrong value");
//                System.exit(0);
//            }
//            if (marksArray[i] > 55){
//                passedInCeedit += creditsArray[i];
//
//            }
//            totalCredit += creditsArray[i];
//            total += creditsArray[i] * marksArray[i];
//        }
////        double totalHalfCerdit = totalCredit/2;
//        System.out.println("Total Credit = " + totalCredit);
//        System.out.println("Total  " + total);
//        System.out.println("Percentage = " + total/ subjectNumbers);
//        if (passedInCeedit > (totalCredit/2)){
//            System.out.println( studntName + " Is Passed ");
//        }else {
//            System.out.println(studntName + " Is Failed ");
//        }
//        System.out.println("Total Failed In Credit = " + (totalCredit - passedInCeedit));
//        System.out.println("Total Passed In Credit = " + passedInCeedit);
//
//        for(int i = 0; i < creditsArray.length;i++){
//            System.out.println("Marks in each subject:  "  + (i + 1) + "  " + (creditsArray[i] * marksArray[i]));
//        }
//        for (int i = 0; i < creditsArray.length;i++){
//            System.out.println("Your Marks For Subject: " + (i + 1) + " Credit " + creditsArray[i] + " Marks " +marksArray[i]);
//        }
//        }
//        }

//    Credit First Step

        Scanner he = new Scanner(System.in);
        double total = 0;
        int numberOfSubject = 0;
        int passedInCredit = 0;
        double totalCredit = 0;

        double halfCredit = totalCredit/2;
        System.out.println("Enter Number Of Subjct ");
        numberOfSubject = he.nextInt();

        int creditArray [] = new int[numberOfSubject];
        int marksArray [] = new int[numberOfSubject];

        for (int i = 0; i < numberOfSubject; i++){
            System.out.println("Enter Marks Of Subject ");
            marksArray[i] = he.nextInt();

            System.out.println("Enter Credit Of Subject ");
            creditArray[i] = he.nextInt();

            totalCredit += creditArray[i];
            total += creditArray[i] * marksArray[i];

            if (marksArray[i] > 50){
                passedInCredit++;
            }
        }


//        Credit Second Step



        System.out.println("Total Marks Is " + total);
        System.out.println("Percentage Is " + total / numberOfSubject);
        System.out.println("Total Credit IS " + totalCredit);
        System.out.println("Total Passed In Subject " + passedInCredit);

        System.out.println("Total Failed In Subject " + (numberOfSubject - passedInCredit));
        if (passedInCredit > halfCredit){
            System.out.println("Student is Passed ");
        }else {
            System.out.println("Student Is Failed ");
        }

        for (int i = 0; i < creditArray.length; i++){
            System.out.println("Number Of Each Subject " + (i + 1) + " " + creditArray[i] * marksArray[i]);
        }
        for (int i = 0; i < creditArray.length ; i++){
            System.out.println("Number For Subject " + (i + 1) + " Credit " + creditArray[i] + " Marks " + marksArray[i]);
        }
    }
}