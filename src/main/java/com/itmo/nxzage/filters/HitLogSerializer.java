package com.itmo.nxzage.filters;

import java.io.IOException;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.itmo.nxzage.POJO.HitLog;
import jakarta.servlet.DispatcherType;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;

@WebFilter(urlPatterns = {"/WEB-INF/index.jsp"}, dispatcherTypes = {DispatcherType.FORWARD})
public class HitLogSerializer implements Filter {

    @Override
    @SuppressWarnings("unchecked")
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        List<HitLog> hitLog = (List<HitLog>) request.getServletContext().getAttribute("hit_log");
        ObjectMapper mapper = new ObjectMapper();
        String serializedHitLog = mapper.writeValueAsString(hitLog);
        request.getServletContext().setAttribute("hit_log_json", serializedHitLog);
        chain.doFilter(request, response);
    }
}
