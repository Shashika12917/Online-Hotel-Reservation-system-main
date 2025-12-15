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




public class Payment extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    
    

    public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}




	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       
		
		String userName = request.getParameter("userName");
        String paymentEmail = request.getParameter("paymentEmail");
        String country = request.getParameter("country");
    	String city = request.getParameter("city");
        String cardtype = request.getParameter("cardtype");
        String cardNumber = request.getParameter("cardNumber");
    	String cardExp = request.getParameter("cardExp");
        String cardCVV = request.getParameter("cardCVV");
       

     // Validate the CVV: Ensure it has exactly 3 digits
        if (cardCVV == null || !cardCVV.matches("\\d{3}")) {
            // Send error message if CVV is invalid
            response.setContentType("text/html");
            response.getWriter().println("<script type=\"text/javascript\">");
            response.getWriter().println("alert('CVV must be exactly 3 digits!');");
            response.getWriter().println("window.history.back();"); // Go back to the payment form
            response.getWriter().println("</script>");
            return; // Stop further processing if CVV is invalid
        }

        // Validate the Card Number: Ensure it has exactly 10 digits
        if (cardNumber == null || !cardNumber.matches("\\d{10}")) {
            // Send error message if Card Number is invalid
            response.setContentType("text/html");
            response.getWriter().println("<script type=\"text/javascript\">");
            response.getWriter().println("alert('Card number must be exactly 10 digits!');");
            response.getWriter().println("window.history.back();"); // Go back to the payment form
            response.getWriter().println("</script>");
            return; // Stop further processing if Card Number is invalid
        }
        
        
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}


        try {
        	
            
            Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel","root","");
            String sql = "INSERT INTO payment(userName, paymentEmail, country,city,cardtype,cardNumber,cardExp,cardCVV) VALUES(?, ?, ?,?,?,?,?,?)";
            preparedStatement = con.prepareStatement(sql);

           
            preparedStatement.setString(1, userName);
            preparedStatement.setString(2, paymentEmail);
            preparedStatement.setString(3, country);
            preparedStatement.setString(4, city);
            preparedStatement.setString(5, cardtype);
            preparedStatement.setString(6, cardNumber);
            preparedStatement.setString(7, cardExp);
            preparedStatement.setString(8, cardCVV);
           

      
            preparedStatement.executeUpdate();

            //send an alert and redirect to home page
            response.setContentType("text/html");
            response.getWriter().println("<script type=\"text/javascript\">");
            response.getWriter().println("alert('Payment successful!');");
            response.getWriter().println("window.location.href = 'home2.jsp';");  // Redirect to home page
            response.getWriter().println("</script>");
            
            
            
           // response.sendRedirect("Paymentdata");

        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }
}
