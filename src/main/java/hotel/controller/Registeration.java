package hotel.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;




public class Registeration extends HttpServlet {
    private static final long serialVersionUID = 1L;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	 // Retrieve user input from the request
    	String email = request.getParameter("email");
        String UserName = request.getParameter("UserName");
        String password = request.getParameter("password");

        
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
        	// Load MySQL JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// Print stack trace if the JDBC driver class is not found
			e.printStackTrace();
		}


        try {
        	
        	 // Establish a connection to the database
            Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel","root","");
            // Prepare the SQL INSERT statement
            String sql = "INSERT INTO users(email, UserName, password) VALUES(?, ?, ?)";
            preparedStatement = con.prepareStatement(sql);

         // Set parameters for the prepared statement
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, UserName);
            preparedStatement.setString(3, password);

         // Execute the insert operation
            preparedStatement.executeUpdate();

         // Redirect to login page upon successful registration
            response.sendRedirect("login.jsp");

        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }
}
