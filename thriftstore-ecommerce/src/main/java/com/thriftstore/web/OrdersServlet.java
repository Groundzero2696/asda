package com.thriftstore.web;

import com.thriftstore.dao.OrderDao;
import com.thriftstore.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="OrdersServlet", urlPatterns = {"/orders"})
public class OrdersServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User u = (User) req.getSession().getAttribute("authUser");
        if (u == null) { resp.sendRedirect(req.getContextPath()+"/login"); return; }

        try (var c = db(req)) {
            var dao = new OrderDao(c);
            req.setAttribute("orders", dao.listByUser(u.getId()));
        } catch (Exception e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/jsp/orders.jsp").forward(req, resp);
    }
}
