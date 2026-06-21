package com.iti.multifilters;


import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;





public class TestServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                   HttpServletResponse response) throws IOException {


    response.setContentType("text/html");

    response.getWriter().println("<h2>Hello From Servlet</h2>");

}
}
