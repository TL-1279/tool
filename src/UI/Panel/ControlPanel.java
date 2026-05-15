package UI.Panel;
import javax.swing.*;
public class ControlPanel extends JPanel {
    public JComboBox<String> mode;
    public JButton btnEnc, btnDecr;
    public ControlPanel(){
        mode = new  JComboBox<>(new String[]{
                "ECB", "CBC", "PCBC", "CFB", "OFB", "CTR"
        });
        btnEnc = new JButton("Encrypt");
        btnDecr = new JButton("Decrypt");

        add(new  JLabel("Mode:"));
        add(mode);
        add(btnEnc);
        add(btnDecr);
    }

    public String getMode(){
        return mode.getSelectedItem().toString();
    }
}
