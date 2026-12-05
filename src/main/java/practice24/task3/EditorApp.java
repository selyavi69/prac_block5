package practice24.task3;

import javax.swing.SwingUtilities;

public class EditorApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EditorFrame(new CreateTextDocument()).setVisible(true));
    }
}
