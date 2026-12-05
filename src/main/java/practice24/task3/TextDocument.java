package practice24.task3;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextDocument implements IDocument {
    private String content = "";
    private Path file;
    private boolean opened;

    @Override
    public void open() {
        opened = false;
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) return;
        Path selected = chooser.getSelectedFile().toPath();
        try {
            String text = Files.readString(selected, StandardCharsets.UTF_8);
            content = text;
            file = selected;
            opened = true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Не удалось открыть файл: " + e.getMessage());
        }
    }

    public boolean isOpened() { return opened; }

    @Override
    public void save() {
        Path selected = file;
        if (selected == null) {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(null) != JFileChooser.APPROVE_OPTION) return;
            selected = chooser.getSelectedFile().toPath();
        }
        try {
            Files.writeString(selected, content, StandardCharsets.UTF_8);
            file = selected;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Не удалось сохранить файл: " + e.getMessage());
        }
    }

    @Override public String getContent() { return content; }
    @Override public void setContent(String content) { this.content = content; }
}
