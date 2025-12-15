<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>HOTEL RESERVATION SYSTEM</title>
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link rel="stylesheet" href="mainthila.css">
        <script src="https://kit.fontawesome.com/dbed6b6114.js" crossorigin="anonymous"></script>
        <link rel="icon" href="images/logo.png" type="image/png">

        <style>
            body {
                font-family: 'Montserrat', sans-serif; /* Set font family */
                margin: 0;
                padding: 0;
            }

            /* Header styles */
            .header {
                background-color: #f8f9fa; /* Header background color */
                padding: 20px; /* Padding around header */
                text-align: center; /* Center header content */
            }

            /* Navigation links */
            .nav-links {
                text-align: center; /* Center the navigation */
                margin: 20px 0; /* Add spacing around the navigation */
            }

            .nav-links ul {
                list-style: none; /* Remove bullet points */
                padding: 0; /* Remove padding */
            }

            .nav-links ul li {
                display: inline-block; /* Display links as block elements */
                margin: 0 15px; /* Space between buttons */
            }

            .nav-links ul li a.button {
                display: inline-block; /* Allow padding */
                padding: 20px 40px; /* Increase button size */
                font-size: 20px; /* Increase font size */
                background-color: #8B4513; /* Brown button background color */
                color: #fff; /* Button text color */
                text-decoration: none; /* Remove underline */
                border-radius: 5px; /* Rounded corners */
                transition: background-color 0.3s; /* Smooth hover effect */
            }

            .nav-links ul li a.button:hover {
                background-color: #5B3A11; /* Darker brown background on hover */
            }
        </style>
    </head>
    <body>
        <!-- Header -->
        <header class="header" id="header">
            <div class="head-top">
                <div class="site-name">
                    <span><h2>VIVA VILLA </h2></span>
                </div>
                <div class="site-nav">
                   
                </div>
            </div>
            <!-- Navigation Links -->
            <nav class="nav-links">
                <ul>
                   <li><a class="button" href="home2.jsp">Home</a></li>
                    <li><a class="button" href="Userdata">User Details</a></li>
                    <li><a class="button" href="Paymentdata">Payment Details</a></li>
                    <li><a class="button" href="Feedbackpage">Feedbacks</a></li>
                    <li><a class="button" href="bookingdata">Booking Details</a></li>
                </ul>
            </nav>
        </header>
        <!-- End of Header -->

        <!-- Footer -->
        <footer class="footer">
            <div class="footer-container">
                <div>
                    <h2>About Us</h2>
                    <p>We are more than a booking platform; we are the architects of unforgettable experiences.</p>
                    <ul class="social-icons">
                        <li class="flex">
                            <i class="fa fa-twitter fa-2x"></i>
                        </li>
                        <li class="flex">
                            <i class="fa fa-facebook fa-2x"></i>
                        </li>
                        <li class="flex">
                            <i class="fa fa-instagram fa-2x"></i>
                        </li>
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
                    <h2>Have A Question?</h2>
                    <div class="contact-item">
                        <span>
                            <i class="fas fa-map-marker-alt"></i>
                        </span>
                        <span>203 Fake St. Mountain View, Colombo 7, Sri Lanka</span>
                    </div>
                    <div class="contact-item">
                        <span>
                            <i class="fas fa-phone-alt"></i>
                        </span>
                        <span>+94 779668367</span>
                    </div>
                    <div class="contact-item">
                        <span>
                            <i class="fas fa-envelope"></i>
                        </span>
                        <span>info@domain.com</span>
                    </div>
                </div>
            </div>
        </footer>
        <!-- End of Footer -->
        <script src="https://cdn.jsdelivr.net/npm/swiper@9/swiper-bundle.min.js"></script>
        <script src="scriptthila.js"></script>
    </body>
</html>
