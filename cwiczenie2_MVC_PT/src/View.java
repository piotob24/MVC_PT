import javax.swing.*;
import java.awt.*;

public class View extends JFrame {

    JTextField textWiek = new JTextField();
    JCheckBox regulamin = new JCheckBox("Akceptuję regulamin");
    JButton btnZatwierdz = new JButton("Zatwierdź");

    public View() {
        super("Formularz weryfikacji");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(2, 3, 5, 5));
        setSize(500, 500);

        JLabel labelWiek = new JLabel("Podaj wiek:", SwingConstants.CENTER);
        labelWiek.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(labelWiek);
        add(textWiek);
        add(regulamin);
        add(btnZatwierdz);

        setVisible(true);
        pack();
    }

    public String getWiekTekst() {
        return textWiek.getText();
    }

    public boolean getRegulamin() {
        return regulamin.isSelected();
    }

    public void setListener(java.awt.event.ActionListener al) {
        btnZatwierdz.addActionListener(al);
    }

    public void pokazKomunikat(String tekst) {
        JOptionPane.showMessageDialog(this, tekst);
    }
}
