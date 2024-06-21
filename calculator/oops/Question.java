package calculator.oops;

public class Question{ // every class super class is Object
    private int firstNumber;
   private   int secondNumber;
    private   String operator;
    private int userAnswer;
    private int systemResult;

    public Question() {
        System.out.println("...............Object Created................");
    }

    public Question(int firstNumber, int secondNumber, String operator, int userAnswer, int systemResult) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
        this.operator = operator;
        this.userAnswer = userAnswer;
        this.systemResult = systemResult;
        System.out.println("...............Object Created................");

    }
    public Question(int firstNumber, int secondNumber) { // construtor overloading
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
    }

    public int getFirstNumber() {
        return firstNumber;
    }

    public int getSecondNumber() {

        return secondNumber;
    }

    public String getOperator() {

        return "(" + operator + ")";
    }

    public int getUserAnswer() {
        return userAnswer;
    }

    public int getSystemResult() {
        return systemResult;
    }

    public void setFirstNumber(int firstNumber) {
        this.firstNumber = firstNumber;
    }

    public void setSecondNumber(int secondNumber) {
        this.secondNumber = secondNumber;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public void setUserAnswer(int userAnswer) {
        this.userAnswer = userAnswer;
    }

    public void setSystemResult(int systemResult) {

        this.systemResult = systemResult;
    }
    @Override
    public String toString() {
        return "Question{" +
                "firstNumber=" + firstNumber +
                ", secondNumber=" + secondNumber +
                ", operator='" + operator + '\'' +
                ", userAnswer=" + userAnswer +
                ", systemResult=" + systemResult +
                '}';
    }
}
