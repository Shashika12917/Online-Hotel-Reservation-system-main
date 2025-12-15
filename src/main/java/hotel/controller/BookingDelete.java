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

//Servlet class for deleting a booking record from the database
public class BookingDelete extends HttpServlet {
	private static final long serialVersionUID = 1L;// Unique identifier for the servlet class

	// Constructor for the servlet
	public BookingDelete() {
		super();
	}

	// doGet method for handling GET request
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		response.getWriter().append("Served at: ").append(request.getContextPath());
	}
	// doPost method for handling POST requests to delete a booking based on email
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Retrieve the email parameter from the request (this is used to find the booking to delete)
		String email = request.getParameter("email");

		try {
			
			// Load the MySQL JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			// Try-with-resources block to establish a database connection and execute the deletion query
			try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");
					PreparedStatement pst = con.prepareStatement("DELETE FROM booking WHERE Email=?")) {
				 // Set the email parameter in the SQL DELETE statement
				pst.setString(1, email);
				// Execute the DELETE statement and get the number of rows affected
				int rowsDeleted = pst.executeUpdate();
				 // Check if any rows were deleted
				if (rowsDeleted > 0) {
					// Redirect to the "Userdata" servlet if the deletion was successful
					response.sendRedirect("bookingdata");
				} else {
					// If no booking with the provided email was found, write a message to the response
					response.getWriter().write("No user found with the provided email.");
				}
			}
		} catch (SQLException | ClassNotFoundException e) {
			// Handle any SQL or JDBC-related exception
			e.printStackTrace();
			response.getWriter().write("Error: " + e.getMessage());
		}
	}
}
