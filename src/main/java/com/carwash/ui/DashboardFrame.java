package com.carwash.ui;

import com.carwash.dao.UserDAO;
import com.carwash.model.User;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private User user;

    public DashboardFrame(User user) {
        super("CarWash - Dashboard");
        this.user = user;
        init();
    }

    private void init() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JPanel menu = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton cajeroBtn = new JButton("Panel Cajero");
        JButton adminBtn = new JButton("Panel Administrador");
        menu.add(new JLabel("Usuario: " + user.getUsername() + " (" + user.getRole() + ")"));
        menu.add(cajeroBtn);
        menu.add(adminBtn);

        CardLayout cards = new CardLayout();
        JPanel content = new JPanel(cards);
        PanelCajero cajeroPanel = new PanelCajero(user);
        PanelAdmin adminPanel = new PanelAdmin(user);
        content.add(cajeroPanel, "CAJERO");
        content.add(adminPanel, "ADMIN");

        cajeroBtn.addActionListener(e -> cards.show(content, "CAJERO"));
        adminBtn.addActionListener(e -> {
            if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
                JOptionPane.showMessageDialog(this, "Acceso denegado: requiere rol ADMIN", "Permiso", JOptionPane.ERROR_MESSAGE);
                return;
            }
            cards.show(content, "ADMIN");
        });

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(menu, BorderLayout.NORTH);
        getContentPane().add(content, BorderLayout.CENTER);
    }
}
