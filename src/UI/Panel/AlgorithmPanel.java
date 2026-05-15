package UI.Panel;
import javax.swing.*;
public class AlgorithmPanel extends JPanel  {
    public JComboBox<String> algo;
    public AlgorithmPanel(){
        algo = new  JComboBox<>(new String[]{
                "DES", "AES", "RSA", "Vigenere", "RailFence"
        });

        add(new  JLabel("Algorithm:"));
        add(algo);

    }

    public String getAlgorithm(){
        return algo.getSelectedItem().toString();
    }
}
