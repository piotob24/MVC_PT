import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.Dimension;

public class KwadratView extends JFrame {
    private JTextField wprowadzText = new JTextField(4);
    private JLabel wynikLabel = new JLabel("");
    private JButton obliczBtn = new JButton("Oblicz");

    public KwadratView() {
        super("Kalkulator MVC");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(300, 150);
        JPanel panel = new JPanel();
        panel.add(wprowadzText);
        panel.add(wynikLabel);
        panel.add(obliczBtn);
        this.add(panel);
    }

    public String getLiczbaInput() {
        return wprowadzText.getText();
    }

    public void setWynik(int wynik) {
        wynikLabel.setText("Wynik: " + wynik);
    }

    public void addObliczListener(ActionListener listenForObliczButton) {
        obliczBtn.addActionListener(listenForObliczButton);
    }
}