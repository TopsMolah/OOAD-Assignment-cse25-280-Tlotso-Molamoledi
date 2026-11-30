import java.io.InputStream;
import java.sql.*;

public class DatabaseManager {
    private static final String URL = "jdbc:h2:./data/bank";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, "sa", "");
    }

    public static void init() {
        try (Connection c = getConnection();
             Statement st = c.createStatement();
             InputStream in = DatabaseManager.class.getResourceAsStream("/schema.sql")) {
            String sql = new String(in.readAllBytes());
            for (String s : sql.split(";")) {
                if (!s.isBlank()) st.execute(s);
            }
        } catch (Exception e) {
            throw new RuntimeException("Database setup failed", e);
        }
    }
}
