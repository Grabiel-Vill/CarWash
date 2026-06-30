package com.carwash.service;

import com.carwash.Database;
import com.carwash.dao.AttendanceDAO;
import com.carwash.dao.PaymentDAO;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;

public class CashierService {
    private final DataSource ds;
    private final AttendanceDAO attendanceDAO;
    private final PaymentDAO paymentDAO;

    public CashierService() {
        this.ds = Database.getDataSource();
        this.attendanceDAO = new AttendanceDAO();
        this.paymentDAO = new PaymentDAO();
    }

    /**
     * Creates an attendance and its payment inside a single transaction.
     * Returns paymentId on success.
     */
    public int createAttendanceAndPayment(int vehicleId, int userId, int serviceId, BigDecimal price, BigDecimal amount, String method) throws Exception {
        try (Connection c = ds.getConnection()) {
            try {
                c.setAutoCommit(false);
                int attendanceId = attendanceDAO.createAttendanceWithConnection(c, vehicleId, userId, serviceId, price);
                int paymentId = paymentDAO.createPaymentWithConnection(c, attendanceId, amount, method);
                c.commit();
                return paymentId;
            } catch (Exception ex) {
                c.rollback();
                throw ex;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }
}
