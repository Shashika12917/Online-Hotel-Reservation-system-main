<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>HOTEL RESERVATION SYSTEM - Login</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="heder.css">
    <link rel="stylesheet" href="log.css">
    <script src="https://kit.fontawesome.com/dbed6b6114.js" crossorigin="anonymous"></script>
    <link rel="icon" href="images/logo.png" type="image/png">
    <link rel="stylesheet" href="https://unicons.iconscout.com/release/v2.1.6/css/unicons.css">
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@300;400;500;600;700;800;900&display=swap" rel="stylesheet">
</head>
<body>

    <!-- Header Section -->
    <header class="header" id="header">
        <div class="head-top">
            <div class="site-name">
                <span><h2>VIVA VILLA</h2></span>
            </div>
            <div class="site-nav">
                <span id="nav-btn">MENU <i class="fas fa-bars"></i></span>
            </div>
        </div>
    </header>

    <!-- Side Navbar -->
    <div class="sidenav" id="sidenav">
        <span class="cancel-btn" id="cancel-btn"><i class="fas fa-times"></i></span>
        <ul class="navbar">
            <li><a href="home.jsp">Home</a></li>
            <li><a href="services.jsp">Services</a></li>
            <li><a href="rooms.jsp">Rooms</a></li>
            <li><a href="customers.jsp">Customers</a></li>
            <li><a href="book.jsp">Book Now</a></li>
            <li><a href = "feedback.jsp">Feedback</a></li>
        </ul>
        <a href="signup.jsp"><button class="btn sign-up">Sign Up</button></a>
        <a href="login.jsp"><button class="btn log-in">Log In</button></a>
    </div>

    <!-- Login Form Section -->
    <section>
        <div class="login-box">
            <form action="homeadmin.jsp" method="POST">
                <h2>Login</h2>
                <div class="input-box">
                    <span class="icon"><ion-icon name="uid"></ion-icon></span>
                    <input type="text" id="uid" name="email" required>
                    <label>Email</label>
                </div>

                <div class="input-box">
                    <span class="icon"><ion-icon name="lock-closed"></ion-icon></span>
                    <input type="password" id="password" name="password" required>
                    <label>Password</label>
                </div>

            
                <button type="submit" name="login" id="login">Login</button>
                
            </form>
            <% 
                // Server-side validation for login credentials
                String email = request.getParameter("email");
                String password = request.getParameter("password");

                if (email != null && password != null) {
                    // Check if email and password match the admin credentials
                    if (email.equals("admin@gmail.com") && password.equals("admin@123")) {
                        // Redirect to admin dashboard if credentials are correct
                        response.sendRedirect("adminDashboard.jsp");
                    } else {
                        out.println("<p style='color:red;'>Invalid email or password. Please try again.</p>");
                    }
                }
            %>
        </div>
    </section>

    <!-- Footer Section -->
    <footer class="footer">
        <div class="footer-container">
            <div>
                <h2>About Us</h2>
                <p>We are more than a booking platform; we are the architects of unforgettable experiences.</p>
                <ul class="social-icons">
                    <li class="flex"><i class="fa fa-twitter fa-2x"></i></li>
                    <li class="flex"><i class="fa fa-facebook fa-2x"></i></li>
                    <li class="flex"><i class="fa fa-instagram fa-2x"></i></li>
                </ul>
            </div>

            <div>
                <h2>Useful Links</h2>
                <a href="#">Blog</a>
                <a href="#">Rooms</a>
                <a href="#">Subscription</a>
                <a href="#">Gift Card</a>
            </div>

            <div>
                <h2>Privacy</h2>
                <a href="#">Career</a>
                <a href="#">About Us</a>
                <a href="#">Contact Us</a>
                <a href="#">Services</a>
            </div>

            <div>
                <h2>Have A Question</h2>
                <div class="contact-item">
                    <span><i class="fas fa-map-marker-alt"></i></span>
                    <span>203 Fake St.Mountain View, Colombo 7, Sri Lanka</span>
                </div>
                <div class="contact-item">
                    <span><i class="fas fa-phone-alt"></i></span>
                    <span>+94 779668367</span>
                </div>
                <div class="contact-item">
                    <span><i class="fas fa-envelope"></i></span>
                    <span>info@domain.com</span>
                </div>
            </div>
        </div>
    </footer>

    <script src="scriptthila.js"></script>
</body>
</html>
