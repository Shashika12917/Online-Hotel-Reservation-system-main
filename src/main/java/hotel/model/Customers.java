package hotel.model;

//The Customers class represents a customer in the hotel system
public class Customers {
    
	 // Private fields to store customer information
    private String email;
    private String username; 
    private String password;

    // Constructor to initialize a new customer object with email, username, and password
    public Customers(String email, String username, String password) {
        this.email = email;// Set the customer's email
        this.username = username;  // Set the customer's username
        this.password = password;  // Set the customer's password
    }

 // Getter method for the customer's email
    public String getEmail() {
        return email;// Return the customer's email
    }
    
    // Setter method for updating the customer's email
    public void setEmail(String email) {
        this.email = email; // Update the customer's email
    }

 // Getter method for the customer's username
    public String getUsername() { 
        return username; // Return the customer's username
    }

 // Setter method for updating the customer's username
    public void setUsername(String username) { 
        this.username = username;  // Update the customer's username
    }


    // Getter method for the customer's password
    public String getPassword() {
        return password; // Return the customer's password
    }
    
    // Setter method for updating the customer's password
    public void setPassword(String password) {
        this.password = password;  // Update the customer's password
    }
}
