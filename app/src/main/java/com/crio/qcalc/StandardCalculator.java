package com.crio.qcalc;

public class StandardCalculator {

    private int result;

    public int getResult() {
        return result;
    }

    public void setResult(int value) {
        this.result = value;
    }

    public void clearResult() {
        this.result = 0;
    }

    public void add(int a, int b) {
        validate(a, b);
        setResult(a + b);
    }

    public void multiply(int a, int b) {
        validate(a, b);
        setResult(a * b);
    }

    public void subtract(int a, int b) {
        validate(a, b);
        setResult(a - b);
    }

    public void divide(int a, int b) {
        validate(a, b);

        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }

        setResult(a / b);
    }

    private void validate(int a, int b) {
        if (a < -1000000 || a > 1000000 || b < -1000000 || b > 1000000) {
            throw new IllegalArgumentException("Input numbers out of allowed range!");
        }
    }
}
