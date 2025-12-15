package hotel.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class Loginadmin extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get user input from the form
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        // Establish connection and validate user
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish connection to the database
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");
            
            // SQL query to check if the user exists with the provided email and password
            String query = "SELECT * FROM users WHERE email = ? AND password = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, email);
            pst.setString(2, password);

            // Execute query
            ResultSet rs = pst.executeQuery();
            
            if ("admin@gmail.com".equals(email) && "Admin@123".equals(password)) {
                // Redirect to the admin dashboard if the credentials are correct
                response.sendRedirect("adminDashboard.jsp");
            } else {
                // If credentials don't match, redirect to an error page
                response.sendRedirect("error.jsp");
            }
            
        } catch (SQLException e) {
        	 // Handle exceptions and print stack trace
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
        	 // Handle exceptions and print stack trace
            e.printStackTrace();
        }
    }
}
