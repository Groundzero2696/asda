package com.thriftstore.web.admin;

import com.thriftstore.dao.OrderDao;
import com.thriftstore.web.BaseServlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="AdminOrdersServlet", urlPatterns = {"/admin/orders"})
public class AdminOrdersServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (var c = db(req)) {
            req.setAttribute("orders", new OrderDao(c).listAllAdmin());
            req.setAttribute("statuses", List.of("PENDING", "PAID", "SHIPPED", "COMPLETED", "CANCELLED"));
        } catch (Exception e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/jsp/admin/orders.jsp").forward(req, resp);
    }
}
