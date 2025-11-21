public class TaskController {

    private TaskView view;
    private TaskDAO dao;
    private TaskTableModel model;

    public TaskController(TaskView view, TaskDAO dao, TaskTableModel model) {
        this.view = view;
        this.dao = dao;
        this.model = model;

        refresh();

        view.btnDodaj.addActionListener(e -> {
            dao.dodaj(view.pole.getText());
            view.pole.setText("");
            refresh();
        });

        view.btnUsun.addActionListener(e -> {
            int row = view.tabela.getSelectedRow();
            if (row != -1) {
                int id = (int) view.tabela.getValueAt(row, 0);
                dao.usun(id);
                refresh();
            }
        });
    }

    private void refresh() {
        model.setData(dao.pobierzWszystkie());
    }
}

