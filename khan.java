import java.util.Scanner;


public class khan {
    public static void main(String[] arge) {

        Scanner my = new Scanner(System.in);
        int numberOfSubject = 1;
        double total = 0;
        int passedInSubject = 0;

        System.out.println("Enter Stduent Name ");
        String stduentName = new Scanner(System.in).nextLine().toUpperCase();

        System.out.println("Enter Number Of Subject ");
        numberOfSubject = my.nextInt();

        double marks [] = new double[numberOfSubject];

        for (int i = 0; i < numberOfSubject; i++){
            System.out.println("Enter Marks Of Subject ");
            marks[i] = my.nextInt();

            total += marks[i];
            if (marks[i] > 40){
                passedInSubject++;
            }
        }
        System.out.println(stduentName);
        System.out.println("Total = " + total);
        System.out.println("Percentage = " + total / numberOfSubject);
        System.out.println("Total Passed In Subject = " + passedInSubject);
        System.out.println("Total Failed In Subject = " + (numberOfSubject - passedInSubject));

        for (int i = 0; i < marks.length; i++){
            System.out.println("Subject Detail " + (i + 1) + " " + marks[i]);
        }
    }
}
























//        Scanner my  = new Scanner(System.in);
//        int numberOfSubject = 1;
//        double total = 0;
//        int failedInSubject = 0;
//        boolean isRepeatAgain = true;
//
//        System.out.println("Enter Number Of Subject: ");
//        numberOfSubject = my.nextInt();
//        double marks [] = new double[numberOfSubject];
//
//            do {
//
//                for (int i = 0; i < numberOfSubject; i++) {
//                    System.out.println("Enter Marks Of Subject: " + (i + 1));
//
//                    marks[i] = my.nextDouble();
//                    total += marks[i];
//                    if (marks[i] > 30) {
//                        failedInSubject++;
//                    }
//                }
//                for (int i = 0; i < numberOfSubject; i++)
//                    System.out.println("Your Marks For " + (i + 1) + " " + marks[i]);
//
//                System.out.println("Total is " + total);
//                System.out.println("Percentage is " + total / numberOfSubject);
//                System.out.println("Total Failed Subject " + (numberOfSubject - failedInSubject));
//                System.out.println("Total Passed Subject " + failedInSubject);
//
//                System.out.println("Do Want to Execute Again (Yes/No)?");
//                String YesOrNo = my.next();
//                if (YesOrNo.equals("Yes")) {
//                    isRepeatAgain = true;
//                     total = 0;
//                     failedInSubject = 0;
//                } else
//                    isRepeatAgain = false;
//                }while (isRepeatAgain);

























