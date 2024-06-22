package calculator;

public class Question {
    private int firstNumber;
    private   String operator;
    private int secondNumber;
    private int answer;
    private int systemRuselt;


    public Question(int firstNumber , int secondNumber , String operator , int answer , int systemRuselt) {
        this.firstNumber = firstNumber;
        this.operator = operator;
        this.secondNumber = secondNumber;
        this.answer = answer;
        this.systemRuselt = systemRuselt;
    }

    public Question(int firstNumber, int secondNumber) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
    }

    public int getFirstNumber() {
        return firstNumber;
    }

    public String getOperator() {
        return operator;
    }

    public int getSecondNumber() {
        return secondNumber;
    }

    public int getAnswer() {
        return answer;
    }

    public int getSystemRuselt() {
        return systemRuselt;
    }

    public void setFirstNumber(int firstNumber) {
        this.firstNumber = firstNumber;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public void setSecondNumber(int secondNumber) {
        this.secondNumber = secondNumber;
    }

    public void setAnswer(int answer) {
        this.answer = answer;
    }

    public void setSystemRuselt(int systemRuselt) {
        this.systemRuselt = systemRuselt;
    }
}



