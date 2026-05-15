package UI.Panel;
import javax.swing.*;
import java.awt.*;

public class FilePanel extends JPanel {
    public JTextField txtPath;
    public JButton btnBrowse, btnDecrFile, btnEncFile;
    public FilePanel() {
        txtPath=new JTextField();
        btnBrowse=new JButton(".....");
        btnDecrFile=new JButton("Decrypt File");
        btnEncFile=new JButton("Encrypt File");

        add(new JLabel("Path:"));
        add(txtPath);
        add(btnBrowse);
        add(btnDecrFile);
        add(btnEncFile);
    }
}
