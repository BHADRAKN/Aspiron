package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/registerUser")
public class UserController extends HttpServlet {

    // Handle GET requests (optional, for testing in browser)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<h2>Register User Endpoint</h2>");
        response.getWriter().println("<p>Please use a POST request to register a user.</p>");
    }

    // Handle POST requests (actual registration)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Read parameters sent from frontend
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Here you would typically save to database (UserDAO)

        // Simple response to test
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<h2>User registered successfully!</h2>");
        response.getWriter().println("<p>Name: " + name + "</p>");
        response.getWriter().println("<p>Email: " + email + "</p>");
    }
}
