package calculator;

public class EncapsulationInQuestion {

    private int firstNumber;
    private int secondNumber;
    private String operator;
    private int answer;
    private int systemRueslt;

    public EncapsulationInQuestion(int firstNumber , int secondNumber ,String operator , int answer , int systemRueslt){
        this.firstNumber = firstNumber;
        this.operator = operator;
        this.secondNumber = secondNumber;
        this.answer = answer;
        this.systemRueslt = systemRueslt;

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

    public void setAnswer(int answer) {
        this.answer = answer;
    }

    public void setSystemRueslt(int systemRueslt) {
        this.systemRueslt = systemRueslt;
    }

    public int getFirstNumber() {
        return firstNumber;
    }

    public int getSecondNumber() {
        return secondNumber;
    }

    public String getOperator() {
        return operator;
    }

    public int getAnswer() {
        return answer;
    }

    public int getSystemRueslt() {
        return systemRueslt;
    }

}
