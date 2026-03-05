package com.mahi;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class aaa extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String course = request.getParameter("course");

        out.println("<html><body>");

        out.println("<h2>Enter City and Age</h2>");

        out.println("<form action='bbb' method='post'>");

        out.println("City: <input type='text' name='city'><br><br>");

        out.println("Age: <input type='text' name='age'><br><br>");

        out.println("<input type='hidden' name='name' value='"+name+"'>");
        out.println("<input type='hidden' name='course' value='"+course+"'>");

        out.println("<input type='submit' value='Submit'>");

        out.println("</form>");

        out.println("</body></html>");

    }
}