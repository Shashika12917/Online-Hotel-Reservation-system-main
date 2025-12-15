package hotel.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//The Feedbackupdate servlet handles updating feedback entries in the database
public class Feedbackupdate extends HttpServlet {
	private static final long serialVersionUID = 1L; // Unique identifier for the servlet

	// Default constructor
	public Feedbackupdate() {
		super();
	}

	
	 // Handles POST requests for updating feedback entries
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 // Retrieve the updated name, email, and comments from the form input
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String Comments = request.getParameter("Comments");
		
		Connection con = null;
	    PreparedStatement pst = null;
		try {
			// Load the MySQL JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			// Establish a connection to the MySQL database
			//Connection 
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");

			// SQL query to update the feedback entry based on the email
			String query = "UPDATE feedback SET name=?,Comments=? WHERE email=? ";
			//PreparedStatement 
			pst = con.prepareStatement(query);

			// Set the updated values for name and comments in the SQL query
			pst.setString(1, name);
			pst.setString(2, Comments);
			pst.setString(3, email);

			// Execute the update query and check if any rows were updated
			int rowsUpdated = pst.executeUpdate();

			// If at least one row was updated, redirect to the feedback page
			if (rowsUpdated > 0) {
	            // Set an attribute to indicate success
	            request.setAttribute("updateSuccess", true);
	        } else {
	            request.setAttribute("errorMessage", "Error: No feedback found for the given email.");
	        }

	        request.getRequestDispatcher("editFeedback.jsp").forward(request, response);
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	        request.setAttribute("errorMessage", "Database error: " + e.getMessage());
	        request.getRequestDispatcher("editFeedback.jsp").forward(request, response);
	    } finally {
	        try {
	            if (pst != null) pst.close();
	            if (con != null) con.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	}

}