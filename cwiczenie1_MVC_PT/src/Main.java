import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TaskDAO dao = new TaskDAO();

            TaskTableModel model = new TaskTableModel(dao.pobierzWszystkie());

            TaskView view = new TaskView(model);

            new TaskController(view, dao, model);
        });
    }
}
