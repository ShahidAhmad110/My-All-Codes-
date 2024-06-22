package calculator;

public class Encapsulation {
    private int firstNumber;
    private String operator;
    private int secondNumber;
    private int answer;
    private int systemRueslt;

    public Encapsulation(int firstNumber, int secondNumber, String operator, int answer, int systemRueslt) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
        this.operator = operator;
        this.answer = answer;
        this.systemRueslt = systemRueslt;

    }

    public Encapsulation() {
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

    public int getSystemRueslt() {
        return systemRueslt;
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

    public void setSystemRueslt(int systemRueslt) {
        this.systemRueslt = systemRueslt;
    }
}


