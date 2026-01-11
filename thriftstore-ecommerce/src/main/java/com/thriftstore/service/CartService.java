package com.thriftstore.service;

import com.thriftstore.model.CartItem;
import com.thriftstore.model.Product;
import com.thriftstore.util.Money;

import java.math.BigDecimal;
import java.util.*;

public class CartService {

    // Session cart structure: Map<Integer productId, Integer qty>
    @SuppressWarnings("unchecked")
    public Map<Integer, Integer> getCartMap(Object sessionValue) {
        if (sessionValue instanceof Map) return (Map<Integer, Integer>) sessionValue;
        return new HashMap<>();
    }

    public void add(Map<Integer, Integer> cart, int productId, int qty) {
        if (qty <= 0) qty = 1;
        cart.put(productId, cart.getOrDefault(productId, 0) + qty);
    }

    public void update(Map<Integer, Integer> cart, int productId, int qty) {
        if (qty <= 0) cart.remove(productId);
        else cart.put(productId, qty);
    }

    public void remove(Map<Integer, Integer> cart, int productId) {
        cart.remove(productId);
    }

    public int countItems(Map<Integer, Integer> cart) {
        int c = 0;
        for (int q : cart.values()) c += q;
        return c;
    }

    public List<CartItem> toCartItems(Map<Integer, Integer> cart, Map<Integer, Product> productsById) {
        List<CartItem> out = new ArrayList<>();
        for (Map.Entry<Integer,Integer> e : cart.entrySet()) {
            Product p = productsById.get(e.getKey());
            if (p != null) out.add(new CartItem(p, e.getValue()));
        }
        // stable ordering for UI
        out.sort(Comparator.comparingInt(a -> a.getProduct().getId()));
        return out;
    }

    public BigDecimal total(List<CartItem> items) {
        BigDecimal t = BigDecimal.ZERO;
        for (CartItem it : items) t = t.add(it.getSubtotal());
        return Money.scale(t);
    }
}
