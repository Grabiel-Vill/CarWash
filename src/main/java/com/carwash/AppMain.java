package com.carwash;

import com.formdev.flatlaf.FlatLightLaf;
import com.carwash.ui.LoginFrame;

import javax.swing.*;
import java.awt.*;

public class AppMain {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            System.err.println("Failed to set FlatLaf look and feel");
        }
        EventQueue.invokeLater(() -> {
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
        });
    }
}
