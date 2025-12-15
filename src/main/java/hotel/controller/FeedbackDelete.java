package hotel.controller;



import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//The FeedbackDelete servlet handles the deletion of feedback entries based on email
public class FeedbackDelete extends HttpServlet {
	private static final long serialVersionUID = 1L;// Unique identifier for the servlet
   
	// Default constructor
    public FeedbackDelete() {
        super();// Call to the superclass constructor
        }
        
    
 // Handling GET requests (currently only serves a simple message)
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter().append("Served at: ").append(request.getContextPath());  // Print context path in response
		
	}

	
	// Handling POST requests for deleting feedback entries
	 protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Retrieve the email parameter from the request
		 String email = request.getParameter("email");

	        try {
	        	 // Load the MySQL JDBC driver
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            // Establish a connection to the MySQL database and prepare the delete statement
	            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");
	                 PreparedStatement pst = con.prepareStatement("DELETE FROM feedback WHERE email=?")) {

	            	// Set the email parameter for the prepared statement
	                pst.setString(1, email);
	                
	             // Execute the delete operation and get the number of affected rows
	                int rowsDeleted = pst.executeUpdate();

	                // Check if any rows were deleted
	                if (rowsDeleted > 0) {
	                    response.sendRedirect("Feedbackpage");// Redirect to feedback page on successful deletion
	                } else {
	                    response.getWriter().write("No user found with the provided email.");// Inform if no matching record was found
	                }
	            }
	        } catch (SQLException | ClassNotFoundException e) {
	            e.printStackTrace();// Print stack trace for debugging
	            response.getWriter().write("Error: " + e.getMessage()); // Write error message to response
	        }
	    }
}
