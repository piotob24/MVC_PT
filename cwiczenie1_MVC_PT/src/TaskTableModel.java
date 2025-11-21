import javax.swing.table.AbstractTableModel;
import java.util.List;

public class TaskTableModel extends AbstractTableModel {

    private List<TaskModel> data;
    private final String[] cols = {"ID", "Treść", "Zrobione"};

    public TaskTableModel(List<TaskModel> data) {
        this.data = data;
    }

    public void setData(List<TaskModel> newData) {
        this.data = newData;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() { return data.size(); }

    @Override
    public int getColumnCount() { return cols.length; }

    @Override
    public Object getValueAt(int r, int c) {
        TaskModel z = data.get(r);
        return switch (c) {
            case 0 -> z.getId();
            case 1 -> z.getTresc();
            case 2 -> z.isZrobione();
            default -> null;
        };
    }

    @Override
    public String getColumnName(int col) { return cols[col]; }
}

