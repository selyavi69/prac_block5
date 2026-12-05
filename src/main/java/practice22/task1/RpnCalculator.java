package practice22.task1;

import java.util.ArrayDeque;
import java.util.Deque;

public class RpnCalculator {
    public double evaluate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Выражение пустое.");
        }

        Deque<Double> stack = new ArrayDeque<>();
        String[] parts = expression.trim().split("\\s+");

        for (String part : parts) {
            if (isOperation(part)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Невозможно выполнить POP для пустого стека.");
                }
                double second = stack.pop();
                double first = stack.pop();
                double result = calculate(first, second, part);
                if (!Double.isFinite(result)) {
                    throw new ArithmeticException("Результат выходит за диапазон double.");
                }
                stack.push(result);
            } else {
                try {
                    double number = Double.parseDouble(part);
                    if (!Double.isFinite(number)) {
                        throw new IllegalArgumentException("Число должно быть конечным: " + part);
                    }
                    stack.push(number);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Неверный элемент: " + part);
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("В выражении не хватает операций.");
        }
        return stack.pop();
    }

    private boolean isOperation(String part) {
        return part.equals("+") || part.equals("-")
                || part.equals("*") || part.equals("/");
    }

    private double calculate(double first, double second, String operation) {
        switch (operation) {
            case "+": return first + second;
            case "-": return first - second;
            case "*": return first * second;
            case "/":
                if (second == 0) {
                    throw new ArithmeticException("Деление на ноль.");
                }
                return first / second;
            default: throw new IllegalArgumentException("Неизвестная операция.");
        }
    }
}

