package UI.Panel;
import javax.swing.*;
public class KeyPanel extends JPanel {
    public JTextField textKey;
    public JButton btnGen, btnSave, btnLoad;

    public KeyPanel(){
        textKey = new JTextField(20);
        btnGen = new JButton("Gen");
        btnSave = new JButton("Save");
        btnLoad = new JButton("Load");

        add(new  JLabel("Key"));
        add(textKey);
        add(btnGen);
        add(btnSave);
        add(btnLoad);

    }

    public String getKey(){
        return textKey.getText();
    }
}
