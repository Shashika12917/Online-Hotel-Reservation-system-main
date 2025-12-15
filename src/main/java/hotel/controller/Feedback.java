package hotel.controller;

//create
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



//The Feedback servlet handles feedback submissions from users
public class Feedback extends HttpServlet {
    private static final long serialVersionUID = 1L; //Unique identifier for the servlet

    // Handling POST requests for feedback submissions
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	 // Retrieving feedback data from the request parameters
        String name = request.getParameter("name"); // Get the user's name
        String email = request.getParameter("email"); // Get the user's email
        String Comments = request.getParameter("Comments"); // Get the feedback comments

        
        Connection connection = null; // Database connection variable
        PreparedStatement preparedStatement = null; // Prepared statement for executing SQL queries
        try {
        	 // Load the MySQL JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace(); // Print stack trace if driver loading fails
		}


        try {
        	
        	 // Establish a connection to the MySQL database
            Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel","root","");
         // SQL query to insert feedback data into the feedback table
            String sql = "INSERT INTO feedback(name, email, Comments) VALUES(?, ?, ?)";
            preparedStatement = con.prepareStatement(sql);// Prepare the SQL statement

         // Set the values for the prepared statement
            preparedStatement.setString(1, name);// Set the name parameter
            preparedStatement.setString(2, email);// Set the email parameter
            preparedStatement.setString(3, Comments);// Set the comments parameter

            // Execute the update to insert the feedback
            preparedStatement.executeUpdate();

         // Redirect the user to a success page after successful submission
            response.sendRedirect("feedbackSuccess.jsp");

        } catch (SQLException e) {
            e.printStackTrace(); // Print stack trace if an SQL error occurs
        }
        
    }
}
