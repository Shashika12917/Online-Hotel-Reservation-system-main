<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Admin Dashboard</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      margin: 0;
      padding: 0;
      background-color: #000; /* Black background */
      color: #fff; /* Default text color to white */
      display: flex;
      justify-content: center;
      align-items: center;
      min-height: 100vh; /* Full viewport height */
    }
    .dashboard {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 20px;
      max-width: 800px;
      width: 100%;
    }
    .dashboard a {
      text-decoration: none; /* Remove underline from links */
      color: inherit; /* Inherit color from parent */
    }
    .dashboard div {
      background-color: #fff; /* White background for divs */
      color: #000; /* Black text */
      padding: 20px;
      box-shadow: 0 0 10px rgba(255, 255, 255, 0.1); /* Light shadow */
      border-radius: 10px;
      text-align: center;
      transition: transform 0.3s;
    }
    .dashboard div:hover {
      transform: translateY(-5px);
    }
    .dashboard div h2 {
      margin-bottom: 10px;
      font-size: 24px;
      color: #000; /* Black text for headings */
    }
    .dashboard div p {
      color: #333; /* Dark gray text for paragraphs */
    }
  </style>
</head>
<body>

  <div class="dashboard">
    <a href="Userdata">
      <div>
        <h2>Users Management</h2>
        <p>Manage user accounts</p>
      </div>
    </a>
    <a href="bookingdata">
      <div>
        <h2>Bookings & Reservations</h2>
        <p>Manage booking details</p>
      </div>
    </a>
    <a href="Paymentdata">
      <div>
        <h2>Payment Reports & Analytics</h2>
        <p>Manage payments</p>
      </div>
    </a>
    <a href="Feedbackpage">
      <div>
        <h2>Feedbacks</h2>
        <p>Manage feedbacks</p>
      </div>
    </a>
  </div>

</body>
</html>
