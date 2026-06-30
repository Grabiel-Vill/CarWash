package com.carwash.dao;

import com.carwash.Database;
import com.carwash.model.Vehicle;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VehicleDAO {
    private final DataSource ds;

    public VehicleDAO() { this.ds = Database.getDataSource(); }

    public Vehicle findByPlate(String plate) {
        String sql = "SELECT id, plate, owner_name, phone FROM vehicles WHERE plate = ?";
        try (Connection c = ds.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, plate);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Vehicle(rs.getInt("id"), rs.getString("plate"), rs.getString("owner_name"), rs.getString("phone"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public int create(Vehicle v) {
        String sql = "INSERT INTO vehicles (plate, owner_name, phone) VALUES (?, ?, ?)";
        try (Connection c = ds.getConnection(); PreparedStatement ps = c.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, v.getPlate());
            ps.setString(2, v.getOwnerName());
            ps.setString(3, v.getPhone());
            int affected = ps.executeUpdate();
            if (affected == 0) return -1;
            try (ResultSet rs = ps.getGeneratedKeys()) { if (rs.next()) return rs.getInt(1); }
        } catch (Exception e) { e.printStackTrace(); }
        return -1;
    }
}
