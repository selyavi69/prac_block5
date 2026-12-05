package practice23.task3;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Передайте x одним аргументом командной строки.");
            return;
        }
        try {
            int x = Integer.parseInt(args[0]);
            Expression expression = new Add(
                    new Subtract(new Multiply(new Variable("x"), new Variable("x")),
                            new Multiply(new Const(2), new Variable("x"))),
                    new Const(1));
            System.out.println(expression.evaluate(x));
        } catch (NumberFormatException e) {
            System.out.println("x должен быть целым числом.");
        }
    }
}
