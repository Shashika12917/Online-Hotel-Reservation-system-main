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

public class Userdelete extends HttpServlet {
	private static final long serialVersionUID = 1L;

	// Default constructor for Userdelete servlet.
	public Userdelete() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Respond with the context path of the servlet
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Retrieve the email parameter from the request
		String email = request.getParameter("email");

		try {
			// Load the MySQL JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Establish a connection to the database
			try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");
					PreparedStatement pst = con.prepareStatement("DELETE FROM users WHERE email=?")) {

				// Set the email parameter in the prepared statement
				pst.setString(1, email);
				
				//Execute the delete operation
				int rowsDeleted = pst.executeUpdate();

				// Check if any rows were deleted and respond accordingly
				if (rowsDeleted > 0) {
					// Redirect to Userdata if deletion was successful
					response.sendRedirect("Userdata");
				} else {
					// Inform the user if no matching email was found
					response.getWriter().write("No user found with the provided email.");
				}
			}
		} catch (SQLException | ClassNotFoundException e) {
			// Handle SQL and ClassNotFound exceptions
			//Print the exception stack trace in case of errors
			e.printStackTrace();
			response.getWriter().write("Error: " + e.getMessage());
		}
	}
}
