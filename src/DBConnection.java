import java.sql.*;

public class DBConnection {
    private static final String url = "jdbc:postgresql://localhost:5432/ecommercedatabase";
    private static final String name = "postgres";
    private static final String password = "paresh@123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, name, password);
    }
}
