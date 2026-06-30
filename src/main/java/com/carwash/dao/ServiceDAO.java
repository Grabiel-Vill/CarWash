package com.carwash.dao;

import com.carwash.Database;
import com.carwash.model.Service;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ServiceDAO {
    private final DataSource ds;

    public ServiceDAO() {
        this.ds = Database.getDataSource();
    }

    public List<Service> listAll() {
        List<Service> res = new ArrayList<>();
        String sql = "SELECT id, name, price, duration_minutes FROM services ORDER BY name";
        try (Connection c = ds.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Service s = new Service(rs.getInt("id"), rs.getString("name"), rs.getBigDecimal("price"), rs.getInt("duration_minutes"));
                res.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return res;
    }

    public Service findById(int id) {
        String sql = "SELECT id, name, price, duration_minutes FROM services WHERE id = ?";
        try (Connection c = ds.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Service(rs.getInt("id"), rs.getString("name"), rs.getBigDecimal("price"), rs.getInt("duration_minutes"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public int create(String name, BigDecimal price, int duration) {
        String sql = "INSERT INTO services (name, price, duration_minutes) VALUES (?, ?, ?)";
        try (Connection c = ds.getConnection(); PreparedStatement ps = c.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setBigDecimal(2, price);
            ps.setInt(3, duration);
            int affected = ps.executeUpdate();
            if (affected == 0) return -1;
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return -1;
    }
}
