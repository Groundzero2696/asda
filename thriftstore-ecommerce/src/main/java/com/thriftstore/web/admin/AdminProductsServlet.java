package com.thriftstore.web.admin;

import com.thriftstore.dao.ProductDao;
import com.thriftstore.web.BaseServlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="AdminProductsServlet", urlPatterns = {"/admin/products"})
public class AdminProductsServlet extends BaseServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (var c = db(req)) {
            req.setAttribute("products", new ProductDao(c).list(null, null));
        } catch (Exception e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/jsp/admin/products.jsp").forward(req, resp);
    }
}
