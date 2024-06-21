package calculator.oops;

import java.util.ArrayList;

public class StudentEncapsulation {
    public static void main(String[] args) {


//        ArrayList<Student>studentArrayList = new ArrayList<>();
//
//        String studentName = " Ahmad ";
//        String studentLastName = " Khan ";
//        String studentFamilyName = " Shinwari ";
//
//        Student student = new Student(studentName,studentLastName,studentFamilyName);
////        student.setStudentName(studentName);
////        student.setStudentLastName(studentLastName);
////        student.setStudentFamilyName(studentFamilyName);
//
//
//        studentName = "Wasim";
//        studentLastName = "Khan";
//        studentFamilyName = "Shinwari";
//        Student student1 = new Student(studentName, studentLastName, studentFamilyName);
//
//        Student student2 = new Student("Umar","Darman","Ahmadzai");
//
//
//        Student student3 = new Student("Raj","Muhammad","Hanguwal");
//
//
//        Student student4 = new Student("Armam", "Gul","Wazer");
//
//
//        studentName = "Khan";
//        studentLastName = "Agha";
//        studentFamilyName = "Wardak";
//        Student student5 = new Student(studentName,studentLastName,studentFamilyName);
//
//
//        studentArrayList.add(student);
//        studentArrayList.add(student1);
//        studentArrayList.add(student2);
//        studentArrayList.add(student3);
//        studentArrayList.add(student4);
//        studentArrayList.add(student5);
//
//
//
//        for (Student qs : studentArrayList) {
//            System.out.println("Student " + qs.getStudentName() + " " + qs.getStudentLastName() + " " + qs.getStudentFamilyName());
//        }
//
//      ArrayList
        ArrayList<Student>studentsArrayList = new ArrayList<>();


        String studentName = "jan";
        String studentLastName = "Muhammad";
        String studentFamilyName = "Shinwari";
        Student student = new Student(studentName,studentLastName,studentFamilyName);

        studentName = "Arman";
        studentLastName = "Khan";
        studentFamilyName = "Afghan";
        Student student1 = new Student(studentName,studentLastName,studentFamilyName);

        studentName = "Gul";
        studentLastName = "Khan";
        studentFamilyName = "Marjan";
         Student student2 = new Student(studentName,studentLastName,studentFamilyName);


         studentsArrayList.add(student);
         studentsArrayList.add(student1);
         studentsArrayList.add(student2);

        for (Student sh : studentsArrayList){
            if (sh.getStudentName().equals("jan")){
                sh.setStudentName("Shahid");
            }
//            System.out.println("Afghan Student " + sh.getStudentName() + " " + sh.getStudentLastName()+ " " + sh.getStudentFamilyName());
            System.out.println(sh.getFullName());
        }
    }

}
