package com.carwash.dao;

import com.carwash.Database;
import com.carwash.model.User;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.sql.DataSource;

public class UserDAO {
    private final DataSource ds;

    public UserDAO() {
        this.ds = Database.getDataSource();
    }

    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT id, username, password_hash, role FROM users WHERE username = ?";
        try (Connection c = ds.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getInt("id"), rs.getString("username"), rs.getString("password_hash"), rs.getString("role"));
                }
                return null;
            }
        }
    }

    public boolean authenticate(String username, String password) throws SQLException {
        User u = findByUsername(username);
        if (u == null) return false;
        return BCrypt.checkpw(password, u.getPasswordHash());
    }
}
