package com.thriftstore.web.admin;

import com.thriftstore.dao.ProductDao;
import com.thriftstore.web.BaseServlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="AdminProductDeleteServlet", urlPatterns = {"/admin/product-delete"})
public class AdminProductDeleteServlet extends BaseServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        int id = safeInt(req.getParameter("id"), 0);
        try (var c = db(req)) {
            new ProductDao(c).delete(id);
        } catch (Exception e) {
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/products");
    }

    private int safeInt(String s, int def) {
        try { return Integer.parseInt(s); } catch (Exception e) { return def; }
    }
}
