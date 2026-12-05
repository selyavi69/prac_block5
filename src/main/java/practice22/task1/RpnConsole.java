package practice22.task1;

import java.util.Scanner;

public class RpnConsole {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите выражение в обратной польской записи: ");
        if (!scanner.hasNextLine()) {
            System.out.println("Выражение не введено.");
            return;
        }
        String expression = scanner.nextLine();

        try {
            double result = new RpnCalculator().evaluate(expression);
            System.out.println("Результат: " + result);
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
