package com.crio.qcalc;

public class App {

    public String getGreeting() {
        return "Hello World!";
    }

    public static void main(String[] args) {

        System.out.println(new App().getGreeting());

        StandardCalculator calc = new StandardCalculator();

        calc.add(1, 2);
        System.out.println(calc.getResult());
        calc.clearResult();

        calc.multiply(1, 5);
        System.out.println(calc.getResult());
        calc.clearResult();   
    }
}
