package com.itmo.nxzage.servlets;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import com.itmo.nxzage.POJO.HitLog;
import com.itmo.nxzage.POJO.HitResult;
import com.itmo.nxzage.services.AreaCheckService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.java.Log;
import com.fasterxml.jackson.databind.ObjectMapper;

@Log
@WebServlet("/WEB-INF/api/check-hit")
public class AreaCheckServlet extends HttpServlet {
    private AreaCheckService areaCheckService;

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO Auto-generated method stub
        log("AreaCheckServlet watching...");
        super.service(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        double x = Double.parseDouble(req.getParameter("x"));
        double y = Double.parseDouble(req.getParameter("y"));
        double r = Double.parseDouble(req.getParameter("r"));
        long startTime = System.nanoTime();
        boolean hit = areaCheckService.checkHit(x, y, r);
        long endTime = System.nanoTime();
        long execTime = endTime - startTime;
        var result = new HitResult(hit, execTime, new Date().toString());
        var log = new HitLog(x, y, r, hit, execTime, result.timestamp());
        updateHitLogs(log);

        if (req.getHeader("Accept").contains("application/json")) {
            ObjectMapper mapper = new ObjectMapper();
            resp.setContentType("application/json");
            resp.getWriter().println(mapper.writeValueAsString(result));
        } else {
            req.setAttribute("log", log);
            req.getRequestDispatcher("/WEB-INF/result.jsp").forward(req, resp);
        }
    }

    @Override
    public void init() throws ServletException {
        areaCheckService = new AreaCheckService();
        super.init();
    }

    @SuppressWarnings("unchecked")
    protected void updateHitLogs(HitLog log) {
        List<HitLog> hitLog;
        hitLog = (List<HitLog>) this.getServletContext().getAttribute("hit_log");
        hitLog.add(log);
    }
}
