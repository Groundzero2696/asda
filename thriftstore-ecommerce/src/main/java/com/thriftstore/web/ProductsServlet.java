package com.thriftstore.web;

import com.thriftstore.dao.ProductDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name="ProductsServlet", urlPatterns = {"/products"})
public class ProductsServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String q = req.getParameter("q");
        String cat = req.getParameter("cat");
        try (var c = db(req)) {
            var dao = new ProductDao(c);
            req.setAttribute("products", dao.list(q, cat));
            req.setAttribute("categories", new ArrayList<>(dao.categories()));
        } catch (Exception e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/jsp/products.jsp").forward(req, resp);
    }
}
