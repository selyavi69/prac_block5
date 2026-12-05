package practice22.task2;

public class CalculatorController {
    private final CalculatorModel model;
    private final CalculatorView view;

    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
        view.setCalculateAction(event -> calculate());
    }

    private void calculate() {
        try {
            view.setResult("Результат: " + model.calculate(view.getExpression()));
        } catch (RuntimeException e) {
            view.setResult("Ошибка: " + e.getMessage());
        }
    }
}
