package com.iti.multifilters;

import jakarta.servlet.*;
import java.io.IOException;




public class LoggerFilter implements Filter {
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("Logger Filter Initialized");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        String ip = servletRequest.getRemoteAddr();

        System.out.println("User IP: " + ip + " at " + System.currentTimeMillis());

        filterChain.doFilter(servletRequest, servletResponse);


    }
    public void destroy(){
        System.out.println("Logger Filter Destroyed");
    }


}
