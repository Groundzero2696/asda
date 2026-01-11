package com.thriftstore.web.api;

import com.google.gson.Gson;
import com.thriftstore.service.CartService;
import com.thriftstore.web.BaseServlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet(name="ApiCartCountServlet", urlPatterns = {"/api/cart-count"})
public class ApiCartCountServlet extends BaseServlet {
    private final CartService cartService = new CartService();
    private final Gson gson = new Gson();

    @SuppressWarnings("unchecked")
    private Map<Integer,Integer> cartMap(HttpSession session) {
        Object o = session.getAttribute("cart");
        if (o instanceof Map) return (Map<Integer,Integer>) o;
        Map<Integer,Integer> m = new HashMap<>();
        session.setAttribute("cart", m);
        return m;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int count = cartService.countItems(cartMap(req.getSession()));
        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson(Map.of("count", count)));
    }
}
