package practice23.task3;

public abstract class BinaryOperation implements Expression {
    protected final Expression left;
    protected final Expression right;
    protected BinaryOperation(Expression left, Expression right) { this.left = left; this.right = right; }
}
