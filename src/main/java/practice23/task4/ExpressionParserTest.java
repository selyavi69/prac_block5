package practice23.task4;

public class ExpressionParserTest {
    public static void main(String[] args) {
        check("x*(y-2)*z+1", 4, 5, 6, 73);
        check("2+3*4", 0, 0, 0, 14);
        check("(2+3)*4", 0, 0, 0, 20);
        check("20/2/2", 0, 0, 0, 5);
        check("--x", 8, 0, 0, 8);
        check("-2147483648", 0, 0, 0, Integer.MIN_VALUE);
        expectError("-(1/0)", "division by zero");
        expectError("2147483647+1", "overflow");
        expectError("50000*50000", "overflow");
        expectError("-(-2147483648)", "overflow");
        expectError("-2147483648/-1", "overflow");
        for (String text : new String[]{"", "()", "1 2", "(x", "x)", "2+", "w", "2147483648", "+x"}) {
            try {
                new ExpressionParser().parse(text);
                throw new AssertionError("Принято неверное выражение: " + text);
            } catch (IllegalArgumentException expected) { }
        }
        System.out.println("Проверки парсера выражений пройдены.");
    }

    private static void check(String text, int x, int y, int z, int expected) {
        int result = new ExpressionParser().parse(text).evaluate(x, y, z);
        if (result != expected) throw new AssertionError(text + ": " + result);
    }

    private static void expectError(String text, String message) {
        try {
            new ExpressionParser().parse(text).evaluate(0, 0, 0);
            throw new AssertionError("Ожидалась ошибка: " + text);
        } catch (ArithmeticException e) {
            if (!message.equals(e.getMessage())) throw new AssertionError(text + ": " + e.getMessage());
        }
    }
}
