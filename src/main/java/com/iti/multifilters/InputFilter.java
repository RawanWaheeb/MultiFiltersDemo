package com.iti.multifilters;

import jakarta.servlet.*;

import java.io.IOException;

public class InputFilter implements Filter {

    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("Input Filter Initialized");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {



        String name = servletRequest.getParameter("name");
        String email = servletRequest.getParameter("email");

        System.out.println("User Input:");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);

        filterChain.doFilter(servletRequest, servletResponse);





    }

    @Override
    public void destroy() {
        System.out.println("Input Filter Destroyed");
    }
}
