package com.thriftstore.web;

import com.thriftstore.util.Db;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;

public abstract class BaseServlet extends HttpServlet {

    protected Connection db(HttpServletRequest req) {
        String dbPath = Db.getDbPath(getServletContext());
        return Db.connect(dbPath);
    }
}
