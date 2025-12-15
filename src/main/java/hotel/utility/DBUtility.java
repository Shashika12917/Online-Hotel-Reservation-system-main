package hotel.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtility {

    private static final String URL = "jdbc:mysql://localhost:3306/hotel"; // Database URL
    private static final String USER = "root"; // Database username
    private static final String PASSWORD = ""; // Database password

    // Static method to establish and return a database connection
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establish the connection using DriverManager
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace(); // Handle driver or SQL exceptions
        }
        return connection; // Return the connection (could be null if an error occurred)
    }

    // Method to close the database connection
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close(); // Close the connection if it's not null
            } catch (SQLException e) {
                e.printStackTrace(); // Handle exception while closing the connection
            }
        }
    }
}
