package com.thriftstore.web;

import com.thriftstore.dao.OrderDao;
import com.thriftstore.dao.ProductDao;
import com.thriftstore.model.CartItem;
import com.thriftstore.model.User;
import com.thriftstore.service.CartService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet(name="CheckoutServlet", urlPatterns = {"/checkout"})
public class CheckoutServlet extends BaseServlet {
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
        hydrateCart(req);
        req.getRequestDispatcher("/WEB-INF/jsp/checkout.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User u = (User) req.getSession().getAttribute("authUser");
        if (u == null) { resp.sendRedirect(req.getContextPath()+"/login"); return; }

        String fullName = req.getParameter("fullName");
        String address = req.getParameter("address");
        String phone = req.getParameter("phone");
        String payment = req.getParameter("payment");

        hydrateCart(req);
        @SuppressWarnings("unchecked")
        List<CartItem> items = (List<CartItem>) req.getAttribute("cartItems");

        try (var c = db(req)) {
            var orderDao = new OrderDao(c);
            int id = orderDao.createOrder(u.getId(), fullName, address, phone, payment, items);

            // clear cart
            cartMap(req.getSession()).clear();

            req.setAttribute("title", "Order placed");
            req.setAttribute("message", "Order #" + id + " created successfully.");
            req.getRequestDispatcher("/WEB-INF/jsp/message.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void hydrateCart(HttpServletRequest req) throws ServletException {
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
    }
}
