package UI.Panel;

import javax.swing.*;


public class InputPanel extends JPanel {
    private JTextArea textArea;
    public InputPanel() {
        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);

    }

    public String getText(){
        return textArea.getText();
    }


}
