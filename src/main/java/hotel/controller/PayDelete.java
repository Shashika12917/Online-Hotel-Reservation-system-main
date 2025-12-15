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

//Servlet implementation for deleting payment records from the database based on the provided email.
public class PayDelete extends HttpServlet {
	private static final long serialVersionUID = 1L;
   //Default constructor for the PayDelete servlet.
    public PayDelete() {
        super();}
        
    
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	// Respond with a message that includes the servlet context path
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

    @Override
	 protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	  // Retrieve the 'paymentEmail' parameter from the request   
    	String paymentEmail = request.getParameter("paymentEmail");

    	// Connect to the database and prepare the DELETE query
	        try {
	        	  // Load the MySQL JDBC driver
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");
	                 PreparedStatement pst = con.prepareStatement("DELETE FROM payment WHERE paymentEmail=?")) {
	            	 // Set the email parameter in the prepared statement
	                pst.setString(1, paymentEmail);
	             // Execute the DELETE statement
	                int rowsDeleted = pst.executeUpdate();
	                // If rows were deleted, redirect to 'Paymentdata'
	                if (rowsDeleted > 0) {
	                    response.sendRedirect("Paymentdata");
	                } else {
	                	// If no rows were deleted, inform the user that no record was found
	                    response.getWriter().write("No user found with the provided email.");
	                }
	            }
	        } catch (SQLException | ClassNotFoundException e) {
	        	// Handle exceptions and print stack trace
	            e.printStackTrace();
	            // Write an error message to the response
	            response.getWriter().write("Error: " + e.getMessage());
	        }
	    }
}
