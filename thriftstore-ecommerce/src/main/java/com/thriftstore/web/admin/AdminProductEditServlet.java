package com.thriftstore.web.admin;

import com.thriftstore.dao.ProductDao;
import com.thriftstore.model.Product;
import com.thriftstore.util.Money;
import com.thriftstore.web.BaseServlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet(name="AdminProductEditServlet", urlPatterns = {"/admin/product-edit"})
public class AdminProductEditServlet extends BaseServlet {

    private static final List<String> CONDITIONS = List.of("LIKE_NEW", "GOOD", "FAIR");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = safeInt(req.getParameter("id"), 0);
        Product p = new Product();
        if (id > 0) {
            try (var c = db(req)) {
                p = new ProductDao(c).findById(id).orElse(new Product());
            } catch (Exception e) {
                throw new ServletException(e);
            }
            req.setAttribute("formTitle", "Edit Product #" + id);
        } else {
            p.setCondition("GOOD");
            p.setPrice(Money.scale(new BigDecimal("0.00")));
            req.setAttribute("formTitle", "New Product");
        }
        req.setAttribute("product", p);
        req.setAttribute("conditions", CONDITIONS);
        req.getRequestDispatcher("/WEB-INF/jsp/admin/product_form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = safeInt(req.getParameter("id"), 0);
        Product p = new Product();
        p.setId(id);
        p.setName(req.getParameter("name"));
        p.setCategory(req.getParameter("category"));
        p.setCondition(req.getParameter("condition"));
        p.setSize(req.getParameter("size"));
        p.setShortDesc(req.getParameter("shortDesc"));
        p.setLongDesc(req.getParameter("longDesc"));
        p.setStock(safeInt(req.getParameter("stock"), 0));

        BigDecimal price;
        try { price = new BigDecimal(req.getParameter("price")); }
        catch (Exception e) { price = BigDecimal.ZERO; }
        p.setPrice(Money.scale(price));

        if (p.getName() == null || p.getName().trim().isEmpty()) {
            req.setAttribute("error", "Name is required");
            req.setAttribute("product", p);
            req.setAttribute("conditions", CONDITIONS);
            req.setAttribute("formTitle", id > 0 ? "Edit Product #" + id : "New Product");
            req.getRequestDispatcher("/WEB-INF/jsp/admin/product_form.jsp").forward(req, resp);
            return;
        }
        if (p.getPrice().doubleValue() <= 0) {
            req.setAttribute("error", "Price must be > 0");
            req.setAttribute("product", p);
            req.setAttribute("conditions", CONDITIONS);
            req.setAttribute("formTitle", id > 0 ? "Edit Product #" + id : "New Product");
            req.getRequestDispatcher("/WEB-INF/jsp/admin/product_form.jsp").forward(req, resp);
            return;
        }

        try (var c = db(req)) {
            var dao = new ProductDao(c);
            if (id > 0) dao.update(p);
            else dao.create(p);
        } catch (Exception e) {
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/products");
    }

    private int safeInt(String s, int def) {
        try { return Integer.parseInt(s); } catch (Exception e) { return def; }
    }
}
