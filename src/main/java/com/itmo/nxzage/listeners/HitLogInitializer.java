package com.itmo.nxzage.listeners;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import com.itmo.nxzage.POJO.HitLog;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class HitLogInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        this.initHitLog(sce);
        ServletContextListener.super.contextInitialized(sce);
    }
    
    private void initHitLog(ServletContextEvent sce) {
        List<HitLog> hitLog = new CopyOnWriteArrayList<>();
        sce.getServletContext().setAttribute("hit_log", hitLog);
    }
}
