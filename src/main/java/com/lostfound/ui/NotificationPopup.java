package com.lostfound.ui;

import com.lostfound.storage.FileHelper;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class NotificationPopup extends JFrame {

    private JPanel listPanel;

    private static final Color BG = new Color(15, 23, 42);
    private static final Color CARD = Color.WHITE;
    private static final Color BORDER = new Color(234, 179, 8);
    private static final Color TEXT = new Color(28, 34, 44);

    public NotificationPopup() {

        setTitle("Notifications");
        setSize(500, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);
        root.setBorder(new EmptyBorder(20, 20, 20, 20));
        add(root);

        // -------- HEADER ----------
        JLabel header = new JLabel("System Notifications");
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setForeground(Color.WHITE);
        root.add(header, BorderLayout.NORTH);

        // -------- LIST PANEL (SCROLLABLE) ----------
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(BG);

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(BG);

        root.add(scroll, BorderLayout.CENTER);

        // -------- BUTTONS ----------
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btns.setOpaque(false);

        JButton refreshBtn = new JButton("Refresh");
        JButton clearBtn = new JButton("Clear All");

        styleButton(refreshBtn);
        styleButton(clearBtn);

        refreshBtn.addActionListener(e -> loadNotifications());
        clearBtn.addActionListener(e -> clearNotifications());

        btns.add(refreshBtn);
        btns.add(clearBtn);

        root.add(btns, BorderLayout.SOUTH);

        // Load notifications at startup
        loadNotifications();
    }

    private void styleButton(JButton b) {
        b.setBackground(BORDER);
        b.setForeground(Color.BLACK);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }

    // ---------- LOAD NOTIFICATIONS ----------
    private void loadNotifications() {

        listPanel.removeAll();

        List<String> notes = FileHelper.getNotifications();

        if (notes.isEmpty()) {
            JLabel empty = new JLabel("No notifications yet.");
            empty.setForeground(Color.WHITE);
            empty.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            listPanel.add(empty);
        } else {

            for (String n : notes) {
                JPanel card = new JPanel();
                card.setLayout(new BorderLayout());
                card.setBackground(CARD);
                card.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER, 2),
                        new EmptyBorder(10, 12, 10, 12)));

                JLabel label = new JLabel("<html>" + n + "</html>");
                label.setForeground(TEXT);
                label.setFont(new Font("Segoe UI", Font.PLAIN, 14));

                card.add(label, BorderLayout.CENTER);

                card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
                listPanel.add(card);

                listPanel.add(Box.createVerticalStrut(10));
            }
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    // ---------- CLEAR NOTIFICATIONS ----------
    private void clearNotifications() {
        FileHelper.saveNotification("###CLEAR_ALL###"); // mark special
        List<String> empty = new java.util.ArrayList<>();
        FileHelper.saveNotificationsList(empty);
        loadNotifications();
    }
}
