public class TaskModel {
    private int id;
    private String tresc;
    private boolean zrobione;

    public TaskModel(int id, String tresc, boolean zrobione) {
        this.id = id;
        this.tresc = tresc;
        this.zrobione = zrobione;
    }

    public int getId() { return id; }
    public String getTresc() { return tresc; }
    public boolean isZrobione() { return zrobione; }
}

