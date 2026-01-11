package com.thriftstore.web;

import com.thriftstore.dao.UserDao;
import com.thriftstore.util.Db;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.Connection;

@WebListener
public class AppBootstrapListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // Initialize SQLite DB if needed and seed default users.
        Db.initIfMissing(sce.getServletContext());

        String dbPath = Db.getDbPath(sce.getServletContext());
        try (Connection c = Db.connect(dbPath)) {
            new UserDao(c).ensureSeedUsers();
        } catch (Exception e) {
            throw new RuntimeException("Bootstrap failed", e);
        }
    }
}
