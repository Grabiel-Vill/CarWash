package com.carwash.ui;

import com.carwash.model.User;

import javax.swing.*;
import java.awt.*;

public class PanelAdmin extends JPanel {
    private User user;

    public PanelAdmin(User user) {
        this.user = user;
        init();
    }

    private void init() {
        setLayout(new BorderLayout());
        JLabel lbl = new JLabel("Panel Administrador - en construcción. Aquí irá la gestión de servicios, usuarios y reportes.");
        lbl.setHorizontalAlignment(SwingConstants.CENTER);
        add(lbl, BorderLayout.CENTER);
    }
}
