package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

@WebServlet("/temp")
public class TemperatureServlet extends HttpServlet {

    @Override
    public void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Read input safely
        String celsiusStr = request.getParameter("celsius");

        if (celsiusStr == null || celsiusStr.trim().isEmpty()) {
            out.println("<html><body>");
            out.println("<h2>Error: No input provided!</h2>");
            out.println("<a href='temperature.html'>Go Back</a>");
            out.println("</body></html>");
            return; // stop further execution
        }

        try {
            double celsius = Double.parseDouble(celsiusStr.trim());
            double fahrenheit = (celsius * 9.0 / 5.0) + 32;

            out.println("<html><body>");
            out.println("<h2>Temperature Conversion Result</h2>");
            out.println("<p>Celsius : " + celsius + " °C</p>");
            out.println("<p>Fahrenheit : " + fahrenheit + " °F</p>");
            out.println("<br><a href='temperature.html'>Convert Again</a>");
            out.println("</body></html>");
        } catch (NumberFormatException e) {
            out.println("<html><body>");
            out.println("<h2>Error: Invalid number format!</h2>");
            out.println("<a href='temperature.html'>Go Back</a>");
            out.println("</body></html>");
        }
    }
}