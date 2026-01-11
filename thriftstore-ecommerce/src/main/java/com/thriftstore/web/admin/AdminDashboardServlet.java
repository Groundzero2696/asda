package com.thriftstore.web.admin;

import com.thriftstore.dao.OrderDao;
import com.thriftstore.dao.ProductDao;
import com.thriftstore.dao.UserDao;
import com.thriftstore.model.Stats;
import com.thriftstore.web.BaseServlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="AdminDashboardServlet", urlPatterns = {"/admin"})
public class AdminDashboardServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (var c = db(req)) {
            var p = new ProductDao(c);
            var u = new UserDao(c);
            var o = new OrderDao(c);

            req.setAttribute("stats", new Stats(p.countProducts(), u.countUsers(), o.countOrders()));
            req.setAttribute("recentOrders", o.listRecent(8));
        } catch (Exception e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/jsp/admin/dashboard.jsp").forward(req, resp);
    }
}
