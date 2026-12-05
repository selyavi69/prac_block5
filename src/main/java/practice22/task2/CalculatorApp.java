package practice22.task2;

import javax.swing.SwingUtilities;

public class CalculatorApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorView view = new CalculatorView();
            new CalculatorController(new CalculatorModel(), view);
            view.setVisible(true);
        });
    }
}
