package com.carwash.dao;

import com.carwash.Database;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PaymentDAO {
    private final DataSource ds;

    public PaymentDAO() { this.ds = Database.getDataSource(); }

    public int createPaymentWithConnection(Connection c, int attendanceId, BigDecimal amount, String method) throws Exception {
        String sql = "INSERT INTO payments (attendance_id, amount, method) VALUES (?, ?, ?)";
        try (PreparedStatement ps = c.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, attendanceId);
            ps.setBigDecimal(2, amount);
            ps.setString(3, method);
            int aff = ps.executeUpdate();
            if (aff == 0) throw new Exception("Failed to create payment");
            try (ResultSet rs = ps.getGeneratedKeys()) { if (rs.next()) return rs.getInt(1); }
        }
        throw new Exception("Failed to retrieve payment id");
    }
}
