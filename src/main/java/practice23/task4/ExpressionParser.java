package practice23.task4;

public class ExpressionParser {
    private String source;
    private int position;

    public TripleExpression parse(String text) {
        if (text == null) throw new IllegalArgumentException("Выражение не задано.");
        source = text;
        position = 0;
        TripleExpression result = parseExpression();
        skipSpaces();
        if (position != source.length()) throw error("Лишний символ");
        return result;
    }

    private TripleExpression parseExpression() {
        TripleExpression result = parseTerm();
        while (true) {
            skipSpaces();
            if (take('+')) result = new Binary(result, parseTerm(), '+');
            else if (take('-')) result = new Binary(result, parseTerm(), '-');
            else return result;
        }
    }

    private TripleExpression parseTerm() {
        TripleExpression result = parseUnary();
        while (true) {
            skipSpaces();
            if (take('*')) result = new Binary(result, parseUnary(), '*');
            else if (take('/')) result = new Binary(result, parseUnary(), '/');
            else return result;
        }
    }

    private TripleExpression parseUnary() {
        skipSpaces();
        if (take('-')) {
            skipSpaces();
            if (position < source.length() && Character.isDigit(source.charAt(position))) {
                int start = position;
                while (position < source.length() && Character.isDigit(source.charAt(position))) position++;
                try {
                    long value = Long.parseLong(source.substring(start, position));
                    if (value == 2147483648L) return (x, y, z) -> Integer.MIN_VALUE;
                    if (value > Integer.MAX_VALUE) throw error("Число выходит за диапазон int");
                    int number = (int) -value;
                    return (x, y, z) -> number;
                } catch (NumberFormatException e) {
                    throw error("Число выходит за диапазон int");
                }
            }
            return new UnaryMinus(parseUnary());
        }
        if (take('(')) {
            TripleExpression result = parseExpression();
            skipSpaces();
            if (!take(')')) throw error("Не закрыта скобка");
            return result;
        }
        if (position < source.length() && Character.isDigit(source.charAt(position))) return parseNumber();
        if (position < source.length() && Character.isLetter(source.charAt(position))) return parseVariable();
        throw error("Ожидалось число, переменная или скобка");
    }

    private TripleExpression parseNumber() {
        int start = position;
        while (position < source.length() && Character.isDigit(source.charAt(position))) position++;
        try {
            int value = Integer.parseInt(source.substring(start, position));
            return (x, y, z) -> value;
        } catch (NumberFormatException e) {
            throw error("Число выходит за диапазон int");
        }
    }

    private TripleExpression parseVariable() {
        char name = source.charAt(position++);
        if (name != 'x' && name != 'y' && name != 'z') throw error("Неизвестная переменная: " + name);
        return (x, y, z) -> name == 'x' ? x : name == 'y' ? y : z;
    }

    private boolean take(char expected) {
        if (position < source.length() && source.charAt(position) == expected) {
            position++;
            return true;
        }
        return false;
    }

    private void skipSpaces() {
        while (position < source.length() && Character.isWhitespace(source.charAt(position))) position++;
    }

    private IllegalArgumentException error(String message) {
        return new IllegalArgumentException(message + " в позиции " + position);
    }

    private static class UnaryMinus implements TripleExpression {
        private final TripleExpression value;
        private UnaryMinus(TripleExpression value) { this.value = value; }
        @Override public int evaluate(int x, int y, int z) {
            int result = value.evaluate(x, y, z);
            try { return Math.negateExact(result); }
            catch (ArithmeticException e) { throw new ArithmeticException("overflow"); }
        }
    }

    private static class Binary implements TripleExpression {
        private final TripleExpression left, right;
        private final char operation;
        private Binary(TripleExpression left, TripleExpression right, char operation) {
            this.left = left; this.right = right; this.operation = operation;
        }
        @Override public int evaluate(int x, int y, int z) {
            int a = left.evaluate(x, y, z);
            int b = right.evaluate(x, y, z);
            try {
                switch (operation) {
                    case '+': return Math.addExact(a, b);
                    case '-': return Math.subtractExact(a, b);
                    case '*': return Math.multiplyExact(a, b);
                    case '/':
                        if (b == 0) throw new ArithmeticException("division by zero");
                        if (a == Integer.MIN_VALUE && b == -1) throw new ArithmeticException("overflow");
                        return a / b;
                    default: throw new IllegalStateException("Неизвестная операция");
                }
            } catch (ArithmeticException e) {
                if ("division by zero".equals(e.getMessage())) throw e;
                throw new ArithmeticException("overflow");
            }
        }
    }
}

