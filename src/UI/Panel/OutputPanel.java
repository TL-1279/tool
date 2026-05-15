package UI.Panel;
import javax.swing.*;
public class OutputPanel extends JPanel {
    private JTextArea textArea;
    public OutputPanel() {
        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);
    }

    public void setText(String text){
        textArea.setText(text);
    }
}
