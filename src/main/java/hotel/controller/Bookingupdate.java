package hotel.controller;

import java.io.IOException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//Servlet class for updating booking information in the database
public class Bookingupdate extends HttpServlet {
	private static final long serialVersionUID = 1L;// Unique identifier for the servlet class

	// Constructor for the servlet
	public Bookingupdate() {
		super();
	}
	

	// doPost method for handling POST requests to update booking details
	protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {

		// Retrieve booking information from the form parameters
		String Name = request.getParameter("Name");
		String Email = request.getParameter("Email");
		String CheckIn = request.getParameter("CheckIn");
		String CheckOut = request.getParameter("CheckOut");
		String Guests = request.getParameter("Guests");

		String RoomType = request.getParameter("RoomType");
		String Rooms = request.getParameter("Rooms");
		String loyalty = request.getParameter("loyalty");

		Connection con = null;
        PreparedStatement pst = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root", "");

            String query = "UPDATE booking SET Name=?,Email=?,CheckIn=?,CheckOut=?,Guests=?,RoomType=?,Rooms=?,loyalty=? WHERE Email=? ";
            pst = con.prepareStatement(query);

        	pst.setString(1, Name);
			pst.setString(2, Email);
			pst.setString(3, CheckIn);
			pst.setString(4, CheckOut);
			pst.setString(5, Guests);
			pst.setString(6, RoomType);
			pst.setString(7, Rooms);
			pst.setString(8, loyalty);

            int rowsUpdated = pst.executeUpdate();

            if (rowsUpdated > 0) {
                response.sendRedirect("bookingdata");
            } else {
                request.setAttribute("errorMessage", "Error in update task");
                // Send back to Userupdate.jsp without a redirect
                request.getRequestDispatcher("Bookingdata.jsp").forward(request, response);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
            request.getRequestDispatcher("Bookingdata.jsp").forward(request, response);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "JDBC Driver not found: " + e.getMessage());
            request.getRequestDispatcher("Bookingdata.jsp").forward(request, response);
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
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	