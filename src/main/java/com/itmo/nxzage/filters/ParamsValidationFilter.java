package com.itmo.nxzage.filters;

import java.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter(urlPatterns = {"/api/*"})
public class ParamsValidationFilter extends HttpFilter {

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        if ("POST".equalsIgnoreCase(req.getMethod())) {
            String xParam = req.getParameter("x");
            String yParam = req.getParameter("y");
            String rParam = req.getParameter("r");
            String errorMsg = null;

            if (xParam == null || yParam == null || rParam == null) {
                errorMsg = "X, Y, R params must be given";
            } else {
                try {
                    double r = Double.parseDouble(rParam);
                    if (r < 1D || r > 4D) {
                        errorMsg = "Radius must be in [1.0;4.0].";
                    }
                    double x = Double.parseDouble(xParam);
                    double y = Double.parseDouble(yParam);
                    if (x < -4D || x > 4D) {
                        errorMsg = "X must be in [-4.0; 4.0].";
                    }
                    if (y < -5D || y > 5D) {
                        errorMsg = "Y must be in [-5.0; 5.0].";
                    }
                } catch (NumberFormatException e) {
                    errorMsg = "X, Y, R should be real numbers.";
                }
            }

            if (errorMsg != null) {
                req.setAttribute("error", errorMsg);
                req.getRequestDispatcher("/WEB-INF/result.jsp").forward(req, res); // TODO Forward to error page
            }
        }

        chain.doFilter(req, res);
    }
        

}
