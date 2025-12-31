package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UsernameDisplayServlet")
public class UsernameDisplayServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");

        out.println("<html><body>");
        if (username != null && !username.trim().isEmpty()) {
            out.println("<h2>Welcome, " + username + "!</h2>");
        } else {
            out.println("<h2>Please enter a valid username!</h2>");
        }
        out.println("</body></html>");
    }
}