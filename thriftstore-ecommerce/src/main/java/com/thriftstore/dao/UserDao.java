package com.thriftstore.dao;

import com.thriftstore.model.User;
import com.thriftstore.util.PasswordUtil;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDao {
    private final Connection conn;

    public UserDao(Connection conn) {
        this.conn = conn;
    }

    public void ensureSeedUsers() throws SQLException {
        // Create admin and user if missing
        if (findByEmail("admin@thrift.local").isEmpty()) {
            createUser("Admin", "admin@thrift.local", "Admin123!", "ADMIN", true);
        }
        if (findByEmail("user@thrift.local").isEmpty()) {
            createUser("Demo User", "user@thrift.local", "User123!", "USER", true);
        }
    }

    public int createUser(String name, String email, String password, String role, boolean active) throws SQLException {
        String salt = PasswordUtil.newSalt();
        String hash = PasswordUtil.hash(password, salt);

        String sql = "INSERT INTO users (name,email,password_hash,salt,role,active,created_at) VALUES (?,?,?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setString(2, email.toLowerCase().trim());
            ps.setString(3, hash);
            ps.setString(4, salt);
            ps.setString(5, role);
            ps.setInt(6, active ? 1 : 0);
            ps.setString(7, Instant.now().toString());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }

    public Optional<AuthRecord> findAuthByEmail(String email) throws SQLException {
        String sql = "SELECT id,name,email,password_hash,salt,role,active FROM users WHERE email = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email.toLowerCase().trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(new AuthRecord(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password_hash"),
                        rs.getString("salt"),
                        rs.getString("role"),
                        rs.getInt("active") == 1
                ));
            }
        }
    }

    public Optional<User> findByEmail(String email) throws SQLException {
        String sql = "SELECT id,name,email,role,active FROM users WHERE email = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email.toLowerCase().trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getInt("active") == 1
                ));
            }
        }
    }

    public List<User> listAll() throws SQLException {
        List<User> out = new ArrayList<>();
        String sql = "SELECT id,name,email,role,active FROM users ORDER BY id DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                out.add(new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getInt("active") == 1
                ));
            }
        }
        return out;
    }

    public void updateRoleAndActive(int id, String role, boolean active) throws SQLException {
        String sql = "UPDATE users SET role=?, active=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, role);
            ps.setInt(2, active ? 1 : 0);
            ps.setInt(3, id);
            ps.executeUpdate();
        }
    }

    public int countUsers() throws SQLException {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) AS c FROM users")) {
            return rs.next() ? rs.getInt("c") : 0;
        }
    }

    public record AuthRecord(int id, String name, String email, String passwordHash, String salt, String role, boolean active) {}
}
