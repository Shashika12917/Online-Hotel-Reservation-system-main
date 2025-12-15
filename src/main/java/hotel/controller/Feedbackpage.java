package hotel.controller;
//read
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hotel.model.Feedbacks;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//The Feedbackpage servlet handles the retrieval of feedback entries and displays them
public class Feedbackpage extends HttpServlet {
    private static final long serialVersionUID = 1L;// Unique identifier for the servlet

    // Handling GET requests to retrieve and display feedback entries
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ArrayList<Feedbacks> feedbackList = new ArrayList<>();
     
        // Declare resources for database operations
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
        	// Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish a connection to the MySQL database
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");

         // SQL query to retrieve all feedback entries from the feedback table
            String query = "SELECT * FROM feedback"; 
            pst = con.prepareStatement(query);
            rs = pst.executeQuery();

            // Process each feedback entry from the result set
            while (rs.next()) {
                String name = rs.getString("name");// Retrieve the name
                String email = rs.getString("email"); // Retrieve the email
                String comments = rs.getString("Comments"); // Changed to lowercase variable

             // Create a Feedbacks object with the retrieved data
                Feedbacks feeds = new Feedbacks(name, email, comments); // Ensure the constructor exists
                feedbackList.add(feeds);// Add the feedback entry to the list
            }

            // Print the number of feedback entries retrieved for debugging
            System.out.println("Number of feedback retrieved: " + feedbackList.size());


            // Set the feedback list as an attribute to pass it to the JSP page
            request.setAttribute("feedbacksList", feedbackList);
            request.getRequestDispatcher("feedbackview.jsp").forward(request, response);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();// Print stack trace if an error occurs
        } finally {
            // Close resources to avoid memory leaks
            try {
                if (rs != null) rs.close();// Close the result set
                if (pst != null) pst.close(); // Close the prepared statement
                if (con != null) con.close(); // Close the database connection
            } catch (SQLException e) {
                e.printStackTrace(); // Print stack trace if closing resources fail
            }
        }
    }
}
