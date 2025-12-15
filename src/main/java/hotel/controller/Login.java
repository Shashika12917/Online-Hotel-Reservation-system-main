package hotel.controller;

import java.io.IOException;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;




public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	String email = request.getParameter("email");
	String password = request.getParameter("password");
	
	try {
        // Load the JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Establish database connection
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");

        // Check if the login is for the admin
        if (email.equals("admin@gmail.com") && password.equals("Admin@2001")) {
            // If it's admin, redirect to admin dashboard
            System.out.println("Admin login successful");
            response.sendRedirect("adminDashboard.jsp");
            return;  // Stop further processing since admin is logged in
        }

        // For regular users
        String query = "SELECT * FROM users WHERE email = ? AND password = ?";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, email);
        pst.setString(2, password);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            // Regular user login successful, redirect to home page
            System.out.println("User login successful");
            response.sendRedirect("home2.jsp");
        } else {
            // Invalid credentials
            System.out.println("Invalid credentials");
            response.sendRedirect("error.jsp");
        }

        con.close();  // Close the connection

    } catch (ClassNotFoundException e) {
        // This catch handles the ClassNotFoundException for the JDBC driver
        e.printStackTrace();
    } catch (SQLException e) {
        // This catch handles any SQL exceptions
        e.printStackTrace();
    }
	
	
	}
	
	

}
