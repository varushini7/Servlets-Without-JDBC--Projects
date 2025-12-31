package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/add")
public class AdditionServlet extends HttpServlet {

    @Override
    public void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String s1 = request.getParameter("num1");
        String s2 = request.getParameter("num2");

        if(s1 == null || s2 == null || s1.isEmpty() || s2.isEmpty()) {
            out.println("<h2>Error: Please enter both numbers!</h2>");
            return;
        }

        try {
            int a = Integer.parseInt(s1);
            int b = Integer.parseInt(s2);

            int sum = a + b;

            out.println("<h2>Addition Result</h2>");
            out.println("Number 1: " + a + "<br>");
            out.println("Number 2: " + b + "<br>");
            out.println("Sum = <b>" + sum + "</b>");
        } catch(NumberFormatException e) {
            out.println("<h2>Error: Please enter valid integers!</h2>");
        }
    }
}