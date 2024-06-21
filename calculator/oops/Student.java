package calculator.oops;
//      ArrayList 1 Step Encupsolation
public class Student {
    private String studentName;
    private String studentLastName;
    private String studentFamilyName;

    public Student(String studentName , String studentLastName , String studentFamilyName){
        this.studentName = studentName;
        this.studentLastName = studentLastName;
        this.studentFamilyName = studentFamilyName;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentLastName() {
        return studentLastName;
    }

    public String getStudentFamilyName() {
        return studentFamilyName;
    }
    //      ArrayList 2 Step Encupsolation

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setStudentLastName(String studentLastName) {
        this.studentLastName = studentLastName;
    }

    public void setStudentFamilyName(String studentFamilyName) {
        this.studentFamilyName = studentFamilyName;
    }


    public String getFullName(){
        return this.studentName + " " + studentLastName + " " + studentFamilyName;
    }

    }



