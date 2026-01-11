package com.thriftstore.web.admin;

import com.thriftstore.dao.OrderDao;
import com.thriftstore.web.BaseServlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="AdminOrderUpdateServlet", urlPatterns = {"/admin/order-update"})
public class AdminOrderUpdateServlet extends BaseServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        int id = safeInt(req.getParameter("id"), 0);
        String status = req.getParameter("status");
        try (var c = db(req)) {
            new OrderDao(c).updateStatus(id, status);
        } catch (Exception e) {
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/orders");
    }

    private int safeInt(String s, int def) {
        try { return Integer.parseInt(s); } catch (Exception e) { return def; }
    }
}
