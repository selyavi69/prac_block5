package practice22.tests;

import practice22.task1.RpnCalculator;

public class RpnCalculatorTest {
    public static void main(String[] args) {
        RpnCalculator calculator = new RpnCalculator();
        check(calculator.evaluate("2 3 +"), 5);
        check(calculator.evaluate("2 3 * 4 5 * +"), 26);
        check(calculator.evaluate("8 2 /"), 4);
        check(calculator.evaluate("2 8 -"), -6);
        check(calculator.evaluate("-2 0.5 *"), -1);
        check(calculator.evaluate("  7\t2 /  "), 3.5);
        expectError(calculator, "");
        expectError(calculator, null);
        expectError(calculator, "+");
        expectError(calculator, "NaN");
        expectError(calculator, "Infinity");
        expectError(calculator, "1e309");
        expectError(calculator, "1e308 1e308 *");
        expectError(calculator, "1 2 + *");
        expectError(calculator, "1 2");
        expectError(calculator, "1 0 /");
        expectError(calculator, "one 2 +");
        System.out.println("Все проверки RPN-калькулятора пройдены.");
    }

    private static void check(double actual, double expected) {
        if (!Double.isFinite(actual) || Math.abs(actual - expected) > 0.000001) {
            throw new AssertionError("Ожидалось " + expected + ", получено " + actual);
        }
    }

    private static void expectError(RpnCalculator calculator, String expression) {
        try {
            calculator.evaluate(expression);
            throw new AssertionError("Для выражения ожидалась ошибка: " + expression);
        } catch (IllegalArgumentException | ArithmeticException expected) {
            // Ошибка ожидаема для этого теста.
        }
    }
}
