package practice22.task2;

import practice22.task1.RpnCalculator;

public class CalculatorModel {
    private final RpnCalculator calculator = new RpnCalculator();

    public String calculate(String expression) {
        return String.valueOf(calculator.evaluate(expression));
    }
}
