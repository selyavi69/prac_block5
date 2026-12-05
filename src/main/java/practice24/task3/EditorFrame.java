package practice24.task3;

import javax.swing.*;
import java.awt.*;

public class EditorFrame extends JFrame {
    private final ICreateDocument factory;
    private IDocument document;
    private final JTextArea textArea = new JTextArea();

    public EditorFrame(ICreateDocument factory) {
        super("Текстовый редактор");
        this.factory = factory;
        this.document = factory.CreateNew();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        setJMenuBar(createMenu());
        setSize(700, 500);
        setLocationRelativeTo(null);
    }

    private JMenuBar createMenu() {
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");

        newItem.addActionListener(event -> newDocument());
        openItem.addActionListener(event -> openDocument());
        saveItem.addActionListener(event -> saveDocument());
        exitItem.addActionListener(event -> dispose());

        file.add(newItem);
        file.add(openItem);
        file.add(saveItem);
        file.addSeparator();
        file.add(exitItem);
        bar.add(file);
        return bar;
    }

    private void newDocument() {
        document = factory.CreateNew();
        textArea.setText(document.getContent());
    }

    private void openDocument() {
        IDocument opened = factory.CreateOpen();
        if (opened != null) {
            document = opened;
            textArea.setText(document.getContent());
        }
    }

    private void saveDocument() {
        document.setContent(textArea.getText());
        document.save();
    }
}
