package com.carwash.ui;

import com.carwash.dao.ServiceDAO;
import com.carwash.dao.UserDAO;
import com.carwash.dao.VehicleDAO;
import com.carwash.model.Service;
import com.carwash.model.User;
import com.carwash.model.Vehicle;
import com.carwash.service.CashierService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.util.List;

public class PanelCajero extends JPanel {
    private User user;
    private JTextField plateField;
    private JTextField ownerField;
    private JTextField phoneField;
    private JComboBox<Service> serviceCombo;
    private JButton createBtn;
    private ServiceDAO serviceDAO = new ServiceDAO();
    private VehicleDAO vehicleDAO = new VehicleDAO();
    private CashierService cashierService = new CashierService();

    public PanelCajero(User user) {
        this.user = user;
        init();
    }

    private void init() {
        setLayout(new BorderLayout());
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.gridx = 0; c.gridy = 0; c.anchor = GridBagConstraints.LINE_END;
        form.add(new JLabel("Placa:"), c);
        c.gridy++; form.add(new JLabel("Propietario:"), c);
        c.gridy++; form.add(new JLabel("Teléfono:"), c);
        c.gridy++; form.add(new JLabel("Servicio:"), c);

        c.gridx = 1; c.gridy = 0; c.anchor = GridBagConstraints.LINE_START;
        plateField = new JTextField(12); form.add(plateField, c);
        c.gridy++; ownerField = new JTextField(20); form.add(ownerField, c);
        c.gridy++; phoneField = new JTextField(14); form.add(phoneField, c);
        c.gridy++; serviceCombo = new JComboBox<>(); form.add(serviceCombo, c);

        add(form, BorderLayout.CENTER);

        JPanel south = new JPanel();
        createBtn = new JButton("Crear Atención y Cobrar");
        south.add(createBtn);
        add(south, BorderLayout.SOUTH);

        loadServices();

        createBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                doCreate();
            }
        });
    }

    private void loadServices() {
        List<Service> services = serviceDAO.listAll();
        DefaultComboBoxModel<Service> model = new DefaultComboBoxModel<>();
        for (Service s : services) model.addElement(s);
        serviceCombo.setModel(model);
    }

    private void doCreate() {
        String plate = plateField.getText().trim();
        String owner = ownerField.getText().trim();
        String phone = phoneField.getText().trim();
        Service s = (Service) serviceCombo.getSelectedItem();
        if (plate.isEmpty() || s == null) {
            JOptionPane.showMessageDialog(this, "Ingrese placa y seleccione un servicio", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            Vehicle v = vehicleDAO.findByPlate(plate);
            int vehicleId;
            if (v == null) {
                Vehicle nv = new Vehicle(); nv.setPlate(plate); nv.setOwnerName(owner); nv.setPhone(phone);
                vehicleId = vehicleDAO.create(nv);
            } else vehicleId = v.getId();

            // Use current user id
            int userId = user.getId();
            BigDecimal price = s.getPrice();
            BigDecimal amount = price; // assume paid full
            int paymentId = cashierService.createAttendanceAndPayment(vehicleId, userId, s.getId(), price, amount, "CASH");
            JOptionPane.showMessageDialog(this, "Pago registrado con id: " + paymentId, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            // clear fields
            plateField.setText(""); ownerField.setText(""); phoneField.setText("");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al crear atención/pago: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
