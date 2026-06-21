package com.iti.multifilters;

import jakarta.servlet.*;

import java.io.IOException;

public class ResponseFilter implements Filter{


    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("Response Filter Initialized");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {


        System.out.println("Before Servlet");
        filterChain.doFilter(servletRequest,servletResponse );

        System.out.println("After Servlet");







    }

    @Override
    public void destroy() {
        System.out.println("Response Filter Destroyed");
    }
}
