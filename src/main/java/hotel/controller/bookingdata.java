package hotel.controller;

//Required imports for servlet functionality, JDBC, and exception handling
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hotel.model.Book;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


//Servlet class for retrieving booking data from the database
public class bookingdata extends HttpServlet {
	private static final long serialVersionUID = 1L;// Unique identifier for the servlet class

	// doGet method to handle GET requests for fetching booking data
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// ArrayList to hold booking records fetched from the database
		ArrayList<Book> BookingList = new ArrayList<>();

		try {
			// Load MySQL JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Establish a connection to the MySQL database
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");

			// SQL query to retrieve all booking records from the 'booking' tabl
			String query = "SELECT * FROM booking";
			PreparedStatement pst = con.prepareStatement(query);
			ResultSet rs = pst.executeQuery();
			
			// Iterate through the result set and retrieve booking details
			while (rs.next()) {
				String Name = rs.getString("Name");// Retrieve guest's name
				String Email = rs.getString("Email"); // Retrieve guest's email
				String CheckIn = rs.getString("CheckIn");// Retrieve check-in date
				String CheckOut = rs.getString("CheckOut"); // Retrieve check-out date
				String Guests = rs.getString("Guests");// Retrieve number of guests
				String RoomType = rs.getString("RoomType"); // Retrieve room type
				String Rooms = rs.getString("Rooms"); // Retrieve number of rooms booked
				String loyalty = rs.getString("loyalty"); // Retrieve loyalty status

				// Create a new Book object with the retrieved data
				Book booked = new Book(Name, Email, CheckIn, CheckOut, Guests, RoomType, Rooms, loyalty);
				
				// Add the Book object to the BookingList
				BookingList.add(booked);
			}
			
			// Log the number of bookings retrieved (for debugging purposes)
			System.out.println("Number of users retrieved: " + BookingList.size());
			
			// Set the BookingList as an attribute to be forwarded to the JSP page
			request.setAttribute("BookList", BookingList);
			
			// Forward the request and response to the Bookingdata.jsp page for display
			request.getRequestDispatcher("Bookingdata.jsp").forward(request, response);
			
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();// Handle exceptions related to SQL and JDBC

		}
	}
}
