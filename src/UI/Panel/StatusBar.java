package UI.Panel;
import javax.swing.*;
import java.awt.*;

public class StatusBar extends JPanel {
    private JLabel statusLabel;

    public StatusBar() {
        setLayout(new BorderLayout());
        statusLabel = new JLabel();
        add(statusLabel, BorderLayout.WEST);

    }

    public void setStatusText(String text) {
        statusLabel.setText(text);
    }
}
