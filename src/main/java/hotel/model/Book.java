package hotel.model;

//Class representing a booking in the hotel system
public class Book {

	// Private fields representing booking details
	private String name;
	private String email;
	private String checkIn;
	private String checkOut;
	private String guests;
	private String roomType;
	private String rooms;
	private String loyalty;

	// Default constructor
	public Book() {
		super();
	}

	// Parameterized constructor to initialize all fields
	public Book(String name, String email, String checkIn, String checkOut, String guests, String roomType,
			String rooms, String loyalty) {
		super();
		this.name = name;
		this.email = email;
		this.checkIn = checkIn;
		this.checkOut = checkOut;
		this.guests = guests;
		this.roomType = roomType;
		this.rooms = rooms;
		this.loyalty = loyalty;
	}

	// Getter for guest's name
	public String getName() {
		return name;
	}

	// Setter for guest's name
	public void setName(String name) {
		this.name = name;
	}

	// Getter for guest's email
	public String getEmail() {
		return email;
	}

	// Setter for guest's email
	public void setEmail(String email) {
		this.email = email;
	}

	// Getter for check-in date
	public String getCheckIn() {
		return checkIn;
	}

	// Setter for check-in date
	public void setCheckIn(String checkIn) {
		this.checkIn = checkIn;
	}

	// Getter for check-out date
	public String getCheckOut() {
		return checkOut;
	}

	// Setter for check-out date
	public void setCheckOut(String checkOut) {
		this.checkOut = checkOut;
	}

	// Getter for number of guests
	public String getGuests() {
		return guests;
	}

	// Setter for number of guests
	public void setGuests(String guests) {
		this.guests = guests;
	}

	// Getter for room type
	public String getRoomType() {
		return roomType;
	}

	// Setter for room type
	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}

	// Getter for number of rooms booked
	public String getRooms() {
		return rooms;
	}

	// Setter for number of rooms booked
	public void setRooms(String rooms) {
		this.rooms = rooms;
	}

	// Getter for loyalty program status
	public String getLoyalty() {
		return loyalty;
	}

	// Setter for loyalty program status
	public void setLoyalty(String loyalty) {
		this.loyalty = loyalty;
	}
}
