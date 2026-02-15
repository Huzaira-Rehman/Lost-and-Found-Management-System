package com.lostfound.admin;

import javax.swing.*;

public class StaffDashboard extends JFrame {
    public StaffDashboard() {
        setTitle("Staff Dashboard");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Welcome, Staff!", SwingConstants.CENTER));
    }
}
