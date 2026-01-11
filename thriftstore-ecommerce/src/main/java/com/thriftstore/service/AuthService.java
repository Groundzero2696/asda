package com.thriftstore.service;

import com.thriftstore.dao.UserDao;
import com.thriftstore.model.User;
import com.thriftstore.util.PasswordUtil;

import java.sql.SQLException;
import java.util.Optional;

public class AuthService {
    private final UserDao userDao;
    public AuthService(UserDao userDao) { this.userDao = userDao; }

    public Optional<User> login(String email, String password) throws SQLException {
        if (email == null || password == null) return Optional.empty();
        var recOpt = userDao.findAuthByEmail(email);
        if (recOpt.isEmpty()) return Optional.empty();
        var rec = recOpt.get();
        if (!rec.active()) return Optional.empty();
        if (!PasswordUtil.verify(password, rec.salt(), rec.passwordHash())) return Optional.empty();
        return Optional.of(new User(rec.id(), rec.name(), rec.email(), rec.role(), rec.active()));
    }

    public Optional<String> register(String name, String email, String password) throws SQLException {
        if (name == null || name.trim().isEmpty()) return Optional.of("Name is required");
        if (email == null || !email.contains("@")) return Optional.of("Valid email is required");
        if (password == null || password.length() < 6) return Optional.of("Password must be at least 6 characters");

        if (userDao.findByEmail(email).isPresent()) return Optional.of("Email already registered");

        userDao.createUser(name.trim(), email.trim(), password, "USER", true);
        return Optional.empty();
    }
}
