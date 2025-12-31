package com.example;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/calculate")
public class SimpleInterestServlet extends HttpServlet {
    public void service(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        PrintWriter out = response.getWriter();
        response.setContentType("text/html");

        String P = request.getParameter("p");
        String R = request.getParameter("r");
        String T = request.getParameter("t");

        if (P == null || R == null || T == null || 
            P.equals("") || R.equals("") || T.equals("")) {
            out.println("Error: Please enter all values!");
            return;
        }

        int p = Integer.parseInt(P);
        int r = Integer.parseInt(R);
        int t = Integer.parseInt(T);

        double si = (p * r * t) / 100.0;

        out.println("<h2>Simple Interest = " + si + "</h2>");
    }
}