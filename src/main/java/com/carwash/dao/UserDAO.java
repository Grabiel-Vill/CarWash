package com.carwash.dao;

import com.carwash.Database;
import com.carwash.model.User;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    private final DataSource ds;

    public UserDAO() { this.ds = Database.getDataSource(); }

    public User findByUsername(String username) {
        String sql = "SELECT id, username, password_hash, role FROM users WHERE username = ?";
        try (Connection c = ds.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new User(rs.getInt("id"), rs.getString("username"), rs.getString("password_hash"), rs.getString("role"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public boolean authenticate(String username, String password) {
        User u = findByUsername(username);
        if (u == null) return false;
        try {
            return org.mindrot.jbcrypt.BCrypt.checkpw(password, u.getPasswordHash());
        } catch (Exception e) { e.printStackTrace(); return false; }
    }
}
