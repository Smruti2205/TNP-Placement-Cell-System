package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class db {
    private static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Replace these with your database URL, username, and password
                String url = "jdbc:mysql://localhost:3306/tpcell";
                String user = "root";
                String password = "root";
                connection = DriverManager.getConnection(url, user, password);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return connection;
    }
}
