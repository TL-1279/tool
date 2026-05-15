package UI.Panel;

import javax.swing.*;
import java.awt.*;

public class BasePanel extends JPanel {
    public BasePanel(String title){
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder(title));
    }
}
