package com.thriftstore.dao;

import com.thriftstore.model.CartItem;
import com.thriftstore.model.Order;
import com.thriftstore.util.Money;

import java.math.BigDecimal;
import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {
    private final Connection conn;
    public OrderDao(Connection conn) { this.conn = conn; }

    public int countOrders() throws SQLException {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) AS c FROM orders")) {
            return rs.next() ? rs.getInt("c") : 0;
        }
    }

    public List<Order> listRecent(int limit) throws SQLException {
        List<Order> out = new ArrayList<>();
        String sql = "SELECT o.*, u.email AS user_email FROM orders o JOIN users u ON o.user_id=u.id ORDER BY o.id DESC LIMIT ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(mapAdmin(rs));
            }
        }
        return out;
    }

    public List<Order> listAllAdmin() throws SQLException {
        List<Order> out = new ArrayList<>();
        String sql = "SELECT o.*, u.email AS user_email FROM orders o JOIN users u ON o.user_id=u.id ORDER BY o.id DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(mapAdmin(rs));
        }
        return out;
    }

    public List<Order> listByUser(int userId) throws SQLException {
        List<Order> out = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE user_id=? ORDER BY id DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(mapUser(rs));
            }
        }
        return out;
    }

    public int createOrder(int userId, String shipTo, String address, String phone, String payment, List<CartItem> items) throws SQLException {
        if (items == null || items.isEmpty()) throw new SQLException("Cannot create order with empty cart");

        BigDecimal total = BigDecimal.ZERO;
        for (CartItem it : items) total = total.add(it.getSubtotal());
        total = Money.scale(total);

        conn.setAutoCommit(false);
        try {
            int orderId;
            String insertOrder = "INSERT INTO orders (user_id, ship_to_name, address, phone, payment_method, status, total, created_at) VALUES (?,?,?,?,?,?,?,?)";
            try (PreparedStatement ps = conn.prepareStatement(insertOrder, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, userId);
                ps.setString(2, shipTo);
                ps.setString(3, address);
                ps.setString(4, phone);
                ps.setString(5, payment);
                ps.setString(6, "PENDING");
                ps.setDouble(7, total.doubleValue());
                ps.setString(8, Instant.now().toString());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    rs.next();
                    orderId = rs.getInt(1);
                }
            }

            String insertItem = "INSERT INTO order_items (order_id, product_id, qty, unit_price, subtotal) VALUES (?,?,?,?,?)";
            String updateStock = "UPDATE products SET stock = MAX(stock - ?, 0) WHERE id=?";
            for (CartItem it : items) {
                double unit = it.getProduct().getPrice().doubleValue();
                double sub = it.getSubtotal().doubleValue();
                try (PreparedStatement ps = conn.prepareStatement(insertItem)) {
                    ps.setInt(1, orderId);
                    ps.setInt(2, it.getProduct().getId());
                    ps.setInt(3, it.getQty());
                    ps.setDouble(4, unit);
                    ps.setDouble(5, sub);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = conn.prepareStatement(updateStock)) {
                    ps.setInt(1, it.getQty());
                    ps.setInt(2, it.getProduct().getId());
                    ps.executeUpdate();
                }
            }

            conn.commit();
            conn.setAutoCommit(true);
            return orderId;
        } catch (SQLException e) {
            conn.rollback();
            conn.setAutoCommit(true);
            throw e;
        }
    }

    public void updateStatus(int id, String status) throws SQLException {
        String sql = "UPDATE orders SET status=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    private Order mapUser(ResultSet rs) throws SQLException {
        Order o = new Order();
        o.setId(rs.getInt("id"));
        o.setUserId(rs.getInt("user_id"));
        o.setShipToName(rs.getString("ship_to_name"));
        o.setAddress(rs.getString("address"));
        o.setPhone(rs.getString("phone"));
        o.setPaymentMethod(rs.getString("payment_method"));
        o.setStatus(rs.getString("status"));
        o.setTotal(Money.scale(BigDecimal.valueOf(rs.getDouble("total"))));
        o.setCreatedAt(rs.getString("created_at"));
        return o;
    }

    private Order mapAdmin(ResultSet rs) throws SQLException {
        Order o = mapUser(rs);
        o.setUserEmail(rs.getString("user_email"));
        return o;
    }
}
