package com.thriftstore.dao;

import com.thriftstore.model.Product;
import com.thriftstore.util.Money;

import java.math.BigDecimal;
import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class ProductDao {
    private final Connection conn;
    public ProductDao(Connection conn) { this.conn = conn; }

    private Product map(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setCategory(rs.getString("category"));
        p.setPrice(Money.scale(BigDecimal.valueOf(rs.getDouble("price"))));
        p.setStock(rs.getInt("stock"));
        p.setCondition(rs.getString("condition"));
        p.setSize(rs.getString("size"));
        p.setShortDesc(rs.getString("short_desc"));
        p.setLongDesc(rs.getString("long_desc"));
        return p;
    }

    public List<Product> list(String q, String cat) throws SQLException {
        List<Product> out = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM products WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (q != null && !q.trim().isEmpty()) {
            sql.append(" AND lower(name) LIKE ?");
            params.add("%" + q.toLowerCase().trim() + "%");
        }
        if (cat != null && !cat.trim().isEmpty()) {
            sql.append(" AND category = ?");
            params.add(cat.trim());
        }
        sql.append(" ORDER BY id DESC");

        try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i=0;i<params.size();i++) ps.setObject(i+1, params.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        }
        return out;
    }

    public List<Product> featured(int limit) throws SQLException {
        List<Product> out = new ArrayList<>();
        String sql = "SELECT * FROM products ORDER BY id DESC LIMIT ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        }
        return out;
    }

    public Optional<Product> findById(int id) throws SQLException {
        String sql = "SELECT * FROM products WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(map(rs));
            }
        }
    }

    public Set<String> categories() throws SQLException {
        Set<String> out = new HashSet<>();
        String sql = "SELECT DISTINCT category FROM products ORDER BY category";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(rs.getString("category"));
        }
        return out;
    }

    public int countProducts() throws SQLException {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) AS c FROM products")) {
            return rs.next() ? rs.getInt("c") : 0;
        }
    }

    public int create(Product p) throws SQLException {
        String sql = "INSERT INTO products (name,category,price,stock,condition,size,short_desc,long_desc,created_at) VALUES (?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice().doubleValue());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getCondition());
            ps.setString(6, p.getSize());
            ps.setString(7, p.getShortDesc());
            ps.setString(8, p.getLongDesc());
            ps.setString(9, Instant.now().toString());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }

    public void update(Product p) throws SQLException {
        String sql = "UPDATE products SET name=?,category=?,price=?,stock=?,condition=?,size=?,short_desc=?,long_desc=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice().doubleValue());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getCondition());
            ps.setString(6, p.getSize());
            ps.setString(7, p.getShortDesc());
            ps.setString(8, p.getLongDesc());
            ps.setInt(9, p.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM products WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
