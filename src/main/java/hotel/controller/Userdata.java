package hotel.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hotel.model.Customers;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//Servlet that retrieves all user data from the database and forwards it to a JSP page for display.
public class Userdata extends HttpServlet {
    private static final long serialVersionUID = 1L;

    //Handles HTTP GET requests to retrieve user data from the database
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	// ArrayList to store users retrieved from the database
    	ArrayList<Customers> userList = new ArrayList<>();

        try {
        	// Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
         // Establish a connection to the MySQL database
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");

         // SQL query to retrieve all records from the 'users' table
            String query = "SELECT * FROM users"; 
            
         // Prepare the SQL query
            PreparedStatement pst = con.prepareStatement(query);
            
         // Execute the query and store the result in a ResultSet 
            ResultSet rs = pst.executeQuery();

         // Loop through the result set and store each user's data in the ArrayList
            while (rs.next()) {
                String email = rs.getString("email");
                String username = rs.getString("UserName"); 
                String password = rs.getString("password");

             // Create a new Customers object with the retrieved data
                Customers customer = new Customers(email, username, password);
                
             // Add the customer to the userList
                userList.add(customer);
            }

         // Output the number of users retrieved for debugging
            System.out.println("Number of users retrieved: " + userList.size());

         // Set the userList as a request attribute to be passed to the JSP page
            request.setAttribute("UserList", userList);
            
         // Forward the request and response to Customerdata.jsp for displaying the users 
            request.getRequestDispatcher("Customerdata.jsp").forward(request, response);
        } catch (SQLException | ClassNotFoundException e) {
        	// Print the exception stack trace in case of errors
            e.printStackTrace();
           
        }
    }
}
