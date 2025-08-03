import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // 1. Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Set DB URL, username, password
            String url = "jdbc:mysql://localhost:3306/zomato_db";  // Replace with your DB name
            String user = "root";         // Replace with your MySQL username
            String password = "2801";         // Replace with your MySQL password (empty if none)

            // 3. Establish connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Database connection successful.");c

        } catch (Exception e) {
            System.out.println("❌ Connection Failed: " + e.getMessage());
        }
        return conn;
    }
}
