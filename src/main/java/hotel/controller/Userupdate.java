package hotel.controller;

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

//servlet processes HTTP POST requests to modify user records in the 'users' table.
public class Userupdate extends HttpServlet {
    private static final long serialVersionUID = 1L;

    //Default constructor for Userupdate servlet.
    public Userupdate() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	// Retrieve user input from the request
    	String email = request.getParameter("email");
        String userName = request.getParameter("UserName");
        String password = request.getParameter("password");

        Connection con = null;
        PreparedStatement pst = null;

        try {
        	// Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
         // Establish a connection to the database
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");

            // Prepare the SQL update statement
            String query = "UPDATE users SET UserName=?, password=? WHERE email=?";
            pst = con.prepareStatement(query);

         // Set the parameters for the prepared statement
            pst.setString(1, userName);
            pst.setString(2, password);
            pst.setString(3, email);

            // Execute the update and retrieve the number of rows updated
            int rowsUpdated = pst.executeUpdate();

            // Check if the update was successful
            if (rowsUpdated > 0) {
            	//Redirect to Userdata servlet if update was successful
                response.sendRedirect("Userdata");
            } else {
                request.setAttribute("errorMessage", "Error in update task");
                // Send back to Userupdate.jsp without a redirect
                request.getRequestDispatcher("Userupdate.jsp").forward(request, response);
            }

        } catch (SQLException e) {
        	// Print the exception stack trace in case of SQL errors
            e.printStackTrace();
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
            request.getRequestDispatcher("Userupdate.jsp").forward(request, response);
        } catch (ClassNotFoundException e) {
        	 // Print the exception stack trace in case the JDBC driver is not found
            e.printStackTrace();
            request.setAttribute("errorMessage", "JDBC Driver not found: " + e.getMessage());
            request.getRequestDispatcher("Userupdate.jsp").forward(request, response);
        } finally {
            // Ensure resources are closed
            try {
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
