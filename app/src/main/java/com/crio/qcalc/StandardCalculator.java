package com.crio.qcalc;

public class StandardCalculator {

    private double result;

    public double getResult() {
        return result;
    }

    public void setResult(double value) {
        this.result = value;
    }

    public void clearResult() {
        this.result = 0;
    }

    // ---------------- INTEGER OPERATIONS ----------------

    public void add(int a, int b) {
        setResult(a + b);
    }

    public void subtract(int a, int b) {
        setResult(a - b);
    }

    public void multiply(int a, int b) {
        setResult(a * b);
    }

    public void divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        // Cast to double to avoid integer division
        setResult((double) a / b);
    }

    // ---------------- DOUBLE OPERATIONS (OVERLOADED) ----------------

    public void add(double a, double b) {
        setResult(a + b);
    }

    public void subtract(double a, double b) {
        setResult(a - b);
    }

    public void multiply(double a, double b) {
        setResult(a * b);
    }

    public void divide(double a, double b) {
        if (b == 0.0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        setResult(a / b);
    }

    // ---------------- VERSION ----------------

    public static void getVersion() {
        System.out.println("Standard Calculator 1.0");
    }
}
