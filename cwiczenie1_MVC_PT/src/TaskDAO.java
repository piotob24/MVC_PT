import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {

    private Connection conn;

    public TaskDAO() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:zadania.db");
            init();
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void init() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS zadania(
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    tresc TEXT NOT NULL,
                    status INTEGER NOT NULL
                );
                """;
        conn.createStatement().execute(sql);
    }

    public void dodaj(String tresc) {
        try (PreparedStatement ps =
                     conn.prepareStatement("INSERT INTO zadania(tresc, status) VALUES (?, 0)")) {
            ps.setString(1, tresc);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void usun(int id) {
        try (PreparedStatement ps =
                     conn.prepareStatement("DELETE FROM zadania WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<TaskModel> pobierzWszystkie() {
        List<TaskModel> lista = new ArrayList<>();
        try (ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM zadania")) {
            while (rs.next()) {
                lista.add(new TaskModel(
                        rs.getInt("id"),
                        rs.getString("tresc"),
                        rs.getInt("status") == 1
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }
}

