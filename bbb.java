package com.mahi;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class bbb extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String course = request.getParameter("course");
        String city = request.getParameter("city");
        String age = request.getParameter("age");

        out.println("<html><body>");

        out.println("<h2>DATA SAVED</h2>");

        out.println("Name: " + name + "<br>");
        out.println("Course: " + course + "<br>");
        out.println("City: " + city + "<br>");
        out.println("Age: " + age + "<br>");

        out.println("</body></html>");

    }
}