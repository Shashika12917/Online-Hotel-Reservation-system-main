package hotel.controller;

//Required imports for servlet functionality, JDBC, and exception handling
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

//Servlet class handling booking operations
public class Booking extends HttpServlet {
	private static final long serialVersionUID = 1L; // Unique identifier for the servlet class (for version control)

	// doPost method to handle POST requests from the client
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// Retrieving booking details from the HTML form using request parameters
		String Name = request.getParameter("Name");
		String Email = request.getParameter("Email");
		String CheckIn = request.getParameter("CheckIn");
		String CheckOut = request.getParameter("CheckOut");
		String Guests = request.getParameter("Guests");
		String RoomType = request.getParameter("RoomType");
		String Rooms = request.getParameter("Rooms");
		String loyalty = request.getParameter("loyalty");

		// Variables for connection and prepared statement to interact with the database
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		// Load the MySQL JDBC driver
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {

			e.printStackTrace(); // Handle exception if driver is not found
		}

		try {
			// Establish a connection to the MySQL database
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");
			// SQL query to insert the booking details into the 'booking' table
			String sql = "INSERT INTO booking(Name, Email, CheckIn,CheckOut,Guests,RoomType,Rooms,loyalty) VALUES(?, ?, ?,?, ?, ?,?, ?)";
			preparedStatement = con.prepareStatement(sql);
			// Prepare the SQL statement with the provided data
			preparedStatement.setString(1, Name);
			preparedStatement.setString(2, Email);
			preparedStatement.setString(3, CheckIn);
			preparedStatement.setString(4, CheckOut);
			preparedStatement.setString(5, Guests);
			preparedStatement.setString(6, RoomType);
			preparedStatement.setString(7, Rooms);
			preparedStatement.setString(8, loyalty);

			// Execute the SQL update to insert the booking record into the database
			preparedStatement.executeUpdate();
			// Redirect the user to the payment page after successful booking
			response.sendRedirect("payment.jsp");

		} catch (SQLException e) {
			e.printStackTrace();// Handle SQL exceptions
		}

	}
}
