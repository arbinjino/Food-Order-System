import java.sql.*;
import java.util.Scanner;

public class InsertData {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Get input from user
        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter food item: ");
        String foodItem = scanner.nextLine();

        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();

        try {
            // 2. Connect to DB
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/foodorder", "root", "2801");

            // 3. Get price of food item from menu table
            String priceQuery = "SELECT price FROM menu WHERE food_item = ?";
            PreparedStatement priceStmt = con.prepareStatement(priceQuery);
            priceStmt.setString(1, foodItem);
            ResultSet rs = priceStmt.executeQuery();

            if (rs.next()) {
                double price = rs.getDouble("price");
                double totalAmount = price * quantity;

                // 4. Insert into orders table
                String insertQuery = "INSERT INTO orders (customer_name, food_item, quantity, total_amount) VALUES (?, ?, ?, ?)";
                PreparedStatement insertStmt = con.prepareStatement(insertQuery);
                insertStmt.setString(1, customerName);
                insertStmt.setString(2, foodItem);
                insertStmt.setInt(3, quantity);
                insertStmt.setDouble(4, totalAmount);

                int rows = insertStmt.executeUpdate();
                System.out.println(rows + " order(s) inserted successfully!");
                System.out.println("Total Amount: ₹" + totalAmount);
            } else {
                System.out.println("Food item not found in menu!");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Database Error: " + e);
        }

        scanner.close();
    }
}
