package com.thriftstore.web;

import com.thriftstore.dao.ProductDao;
import com.thriftstore.model.CartItem;
import com.thriftstore.service.CartService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(name="CartServlet", urlPatterns = {"/cart"})
public class CartServlet extends BaseServlet {
    private final CartService cartService = new CartService();

    @SuppressWarnings("unchecked")
    private Map<Integer,Integer> cartMap(HttpSession session) {
        Object o = session.getAttribute("cart");
        if (o instanceof Map) return (Map<Integer,Integer>) o;
        Map<Integer,Integer> m = new HashMap<>();
        session.setAttribute("cart", m);
        return m;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (var c = db(req)) {
            var dao = new ProductDao(c);
            Map<Integer,Integer> cart = cartMap(req.getSession());
            Map<Integer, com.thriftstore.model.Product> productsById = new HashMap<>();
            for (Integer pid : cart.keySet()) {
                dao.findById(pid).ifPresent(p -> productsById.put(pid, p));
            }
            List<CartItem> items = cartService.toCartItems(cart, productsById);
            req.setAttribute("cartItems", items);
            req.setAttribute("cartTotal", cartService.total(items));
        } catch (Exception e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/jsp/cart.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String action = req.getParameter("action");
        int productId = safeInt(req.getParameter("productId"), 0);
        int qty = safeInt(req.getParameter("qty"), 1);

        Map<Integer,Integer> cart = cartMap(req.getSession());
        if ("add".equals(action)) {
            cartService.add(cart, productId, qty);
        } else if ("update".equals(action)) {
            cartService.update(cart, productId, qty);
        } else if ("remove".equals(action)) {
            cartService.remove(cart, productId);
        }
        resp.setStatus(200);
    }

    private int safeInt(String s, int def) {
        try { return Integer.parseInt(s); } catch (Exception e) { return def; }
    }
}
