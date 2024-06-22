public class MyPracticeObject {

    private int firstNumber;
    private int secondNumber;
    private int operator;
    private String stringOperator;
    private int answer;
    private int systemRuselt;

    public MyPracticeObject(int firstNumber, int secondNumber, int operator, String stringOperator, int answer, int systemRuselt) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
        this.operator = operator;
        this.stringOperator = stringOperator;
        this.answer = answer;
        this.systemRuselt = systemRuselt;
    }

    public int getFirstNumber() {
        return firstNumber;
    }

    public int getSecondNumber() {
        return secondNumber;
    }

    public int getOperator() {
        return operator;
    }

    public String getStringOperator() {
        return stringOperator;
    }

    public int getAnswer() {
        return answer;
    }

    public int getSystemRuselt() {
        return systemRuselt;
    }
}

