
/*
*   Document   : GreetingServlet
*   Created on : 31 Mar 2026, 4:27:53 pm
*   Author     : S76272_Nurdayana Batrisya
*/


package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "GreetingServlet", urlPatterns = {"/GreetingServlet"})
public class GreetingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Retrieve a request parameter named name.
        String name = request.getParameter("name");

        // 2.  If the parameter is not provided, set the value to Guest.
        if (name == null || name.trim().isEmpty()) {
            name = "Guest";
        }

        // 3. Pass the name to a JSP page named greeting.jsp.
        request.setAttribute("userName", name);

        // 4. Forward the request to greeting.jsp
        request.getRequestDispatcher("greeting.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}