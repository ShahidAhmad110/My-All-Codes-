import java.util.Scanner;

public class shahid {
    public static void main(String[] args) {

//        Scanner my = new Scanner(System.in);
//        double total = 0;
//        int numberOfSubject = 1;
//        int passedInSubject = 0;
//        boolean isRepeatAgain = true;
//
//        System.out.println("Enter Number Of Subject: ");
//        numberOfSubject = my.nextInt();
//        double marks[] = new double[numberOfSubject];
//
//        do {
//            for (int i = 0; i < numberOfSubject; i++) {
//                System.out.println("Enter Marks Of Subject: " + (i + 1));
//
//                marks[i] = my.nextDouble();
//                total += marks[i];
//                if (marks[i] > 30) {
//                    passedInSubject++;
//                }
//            }
//
//            for (int i = 0; i < numberOfSubject; i++) {
//                System.out.println("Your Marks For: " + (i + 1) + " " + marks[i]);
//            }
//            System.out.println("Total Is " + total);
//            System.out.println("Percentage Is " + total / numberOfSubject);
//            System.out.println("Total Failed Subject " + (numberOfSubject - passedInSubject));
//            System.out.println("Total Passed Subject " + passedInSubject);

//            System.out.println("Do Your Want to Execute Again Yes/No ?");
//            String YesOrNo = my.next();
//            if (YesOrNo.equals("Yes")) {
//                isRepeatAgain = true;
//                total = 0;
//                passedInSubject = 0;
//            } else
//                isRepeatAgain = false;
//            }while (isRepeatAgain) ;
//
//    }
//    }
//   School Ruselt

    Scanner he = new Scanner(System.in);
    double total = 0;
    int numberOfSubject = 0;
    int passedInSubject = 0;

        System.out.println("Enter Number Of Subject ");
        numberOfSubject = he.nextInt();

        int marks [] = new int[numberOfSubject];

        for (int i = 0; i < numberOfSubject; i++){
            System.out.println("Enter Marks Of Subject ");
            marks[i] = he.nextInt();

            total += marks[i];

            if (marks[i] > 30){
                ++passedInSubject;
            }
        }
        System.out.println("Total Marks " + total);
        System.out.println("Percentage Is " + total / numberOfSubject);
        System.out.println("Total Passed In Subject " + passedInSubject);
        System.out.println("Total Failed In Subject " + (numberOfSubject - passedInSubject));

        for (int i = 0; i < marks.length; i++){
            System.out.println("Number For Each Subject " + marks[i]);
        }


    }
}


