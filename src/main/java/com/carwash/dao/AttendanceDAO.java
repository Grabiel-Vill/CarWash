package com.carwash.dao;

import com.carwash.Database;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AttendanceDAO {
    private final DataSource ds;

    public AttendanceDAO() { this.ds = Database.getDataSource(); }

    public int createAttendanceWithConnection(Connection c, int vehicleId, int userId, int serviceId, BigDecimal price) throws Exception {
        String sql = "INSERT INTO attendances (vehicle_id, user_id, service_id, status, price) VALUES (?, ?, ?, 'PENDING', ?)";
        try (PreparedStatement ps = c.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, vehicleId);
            ps.setInt(2, userId);
            ps.setInt(3, serviceId);
            ps.setBigDecimal(4, price);
            int aff = ps.executeUpdate();
            if (aff == 0) throw new Exception("Failed to create attendance");
            try (ResultSet rs = ps.getGeneratedKeys()) { if (rs.next()) return rs.getInt(1); }
        }
        throw new Exception("Failed to retrieve attendance id");
    }
}
