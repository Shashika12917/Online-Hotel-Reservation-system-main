package hotel.model;

// The Feedbacks class represents a feedback entry in the hotel system
public class Feedbacks {
    private String name;// Stores the name of the customer providing feedback
    private String email;// Stores the email of the customer providing feedback
    private String Comments; // Stores the feedback comments provided by the customer

 // Constructor to initialize the Feedbacks object with name, email, and comments
    public Feedbacks(String name, String email, String Comments) {
        this.name = name;
        this.email = email;
        this.Comments = Comments;
    }

    // Getter method to retrieve the name of the customer
    public String getName() {
        return name;
    }
    // Getter method to retrieve the email of the custome
    public String getEmail() {
        return email;
    }
 // Getter method to retrieve the comments from the feedback
    public String getComments() {
        return Comments;
    }
}
