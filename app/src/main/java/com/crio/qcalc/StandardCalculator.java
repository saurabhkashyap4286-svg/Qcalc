package com.crio.qcalc;

public class StandardCalculator {
    protected double result;

    public double getResult() {
        return result;
    }

    public void setResult(double value) {
        this.result = value;
    }

    public void clearResult() {
        this.result = 0;
    }

    public final void add(int num1, int num2) {
        add((double) num1, (double) num2);
    }

    public final void subtract(int num1, int num2) {
        subtract((double) num1, (double) num2);
    }

    public final void multiply(int num1, int num2) {
        multiply((double) num1, (double) num2);
    }

    public final void divide(int num1, int num2) {
        divide((double) num1, (double) num2);
    }

    public final void add(double num1, double num2) {
        double result = num1 + num2;

        if (Double.isInfinite(result)) {
            throw new ArithmeticException("Double overflow");
        }

        this.result = result;
    }

    public final void subtract(double num1, double num2) {
        double result = num1 - num2;

        if (Double.isInfinite(result)) {
            throw new ArithmeticException("Double overflow");
        }

        this.result = result;
    }

    public final void multiply(double num1, double num2) {
        double result = num1 * num2;

        if (Double.isInfinite(result)) {
            throw new ArithmeticException("Double overflow");
        }

        this.result = result;
    }

    public final void divide(double num1, double num2) {
        if (num2 == 0.0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }

        double result = num1 / num2;

        if (Double.isInfinite(result)) {
            throw new ArithmeticException("Double overflow");
        }

        this.result = result;
    }
    public void printResult() {
        System.out.println("Standard Calculator Result:" + result);
    }

    public static void getVersion() {
        System.out.println("Standard Calculator 1.0");
    }






}
