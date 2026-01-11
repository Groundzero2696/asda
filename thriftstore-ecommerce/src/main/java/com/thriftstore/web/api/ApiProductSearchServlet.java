package com.thriftstore.web.api;

import com.google.gson.Gson;
import com.thriftstore.dao.ProductDao;
import com.thriftstore.model.Product;
import com.thriftstore.web.BaseServlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name="ApiProductSearchServlet", urlPatterns = {"/api/product-search"})
public class ApiProductSearchServlet extends BaseServlet {
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String q = req.getParameter("q");
        List<Product> products = new ArrayList<>();
        try (var c = db(req)) {
            products = new ProductDao(c).list(q, null);
        } catch (Exception e) {
            throw new ServletException(e);
        }
        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson(products));
    }
}
