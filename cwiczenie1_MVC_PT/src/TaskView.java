import javax.swing.*;
import java.awt.*;

public class TaskView extends JFrame {

    public JTextField pole = new JTextField(20);
    public JButton btnDodaj = new JButton("Dodaj");
    public JButton btnUsun = new JButton("Usuń");
    public JTable tabela;

    public TaskView(TaskTableModel model) {
        super("To-Do SQLite + JTable");
        setSize(500, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        tabela = new JTable(model);

        JPanel top = new JPanel();
        top.add(pole);
        top.add(btnDodaj);
        top.add(btnUsun);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        setVisible(true);
    }
}

