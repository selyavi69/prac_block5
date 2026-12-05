package practice22.task2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CalculatorView extends JFrame {
    private final JTextField expression = new JTextField();
    private final JLabel result = new JLabel("Введите выражение в ОПН");
    private final JButton calculate = new JButton("Вычислить");

    public CalculatorView() {
        super("RPN-калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        add(expression, BorderLayout.NORTH);
        add(result, BorderLayout.CENTER);
        add(calculate, BorderLayout.SOUTH);
        setSize(420, 140);
        setLocationRelativeTo(null);
    }

    public String getExpression() { return expression.getText(); }
    public void setResult(String text) { result.setText(text); }
    public void setCalculateAction(ActionListener action) { calculate.addActionListener(action); }
}
