package practice23.task4;

public class ExpressionTable {
    public static void main(String[] args) {
        String text = "1000000*x*x*x*x*x/(x-1)";
        try {
            TripleExpression expression = new ExpressionParser().parse(text);
            System.out.println("x\tf");
            for (int x = 0; x <= 10; x++) {
                try {
                    System.out.println(x + "\t" + expression.evaluate(x, 0, 0));
                } catch (ArithmeticException e) {
                    System.out.println(x + "\t" + e.getMessage());
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка выражения: " + e.getMessage());
        }
    }
}
