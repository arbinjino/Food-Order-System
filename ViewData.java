import java.sql.*;

public class ViewData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/foodorder?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "2801";

        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to the database
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to MySQL Database Successfully!");
            System.out.println("Order List:");
            System.out.println("-----------");

            // Execute the query
            String query = "SELECT * FROM orders";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            // Read the results
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("customer_name");
                String food = rs.getString("food_item");
                int qty = rs.getInt("quantity");

                // Handle possible null values for total_price
                int price = rs.getObject("total_price") != null ? rs.getInt("total_price") : 0;

                System.out.println(id + " | " + name + " | " + food + " | " + qty + " | ₹" + price);
            }

            conn.close();

        } catch (ClassNotFoundException e) {
            System.out.println("❌ JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ Database Error: " + e.getMessage());
        }
    }
}
