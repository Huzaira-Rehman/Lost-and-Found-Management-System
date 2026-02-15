package com.lostfound.auth;

import com.lostfound.ui.MainDashboard;
import com.lostfound.models.User;
import com.lostfound.models.UserRole;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginUI extends JFrame {

    private JTextField userField;
    private JPasswordField passField;
    private JLabel errorLabel;

    public LoginUI() {
        setTitle("Lost & Found – Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 540);
        setLocationRelativeTo(null);
        setResizable(false);

        // Background panel
        GradientPanel root = new GradientPanel();
        root.setLayout(new BorderLayout());
        setContentPane(root);

        // LEFT SIDE PANEL
        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setOpaque(false);

        JLabel title = new JLabel("Lost & Found");
        title.setForeground(new Color(237, 245, 255));
        title.setFont(new Font("Segoe UI", Font.BOLD, 36));

        JLabel tagline = new JLabel("Smart recovery made easy");
        tagline.setForeground(new Color(148, 163, 184));
        tagline.setFont(new Font("Segoe UI", Font.PLAIN, 18));

        JPanel leftText = new JPanel();
        leftText.setOpaque(false);
        leftText.setLayout(new BoxLayout(leftText, BoxLayout.Y_AXIS));
        leftText.add(title);
        leftText.add(Box.createVerticalStrut(12));
        leftText.add(tagline);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        leftPanel.add(leftText, gbc);

        // RIGHT CARD PANEL
        JPanel rightWrapper = new JPanel(new GridBagLayout());
        rightWrapper.setOpaque(false);

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(360, 380));
        card.setBackground(new Color(15, 23, 42));
        card.setBorder(new EmptyBorder(28, 32, 32, 32));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel header = new JLabel("Welcome back");
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JLabel subHeader = new JLabel("Sign in to continue");
        subHeader.setForeground(new Color(148, 163, 184));
        subHeader.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        card.add(header);
        card.add(Box.createVerticalStrut(4));
        card.add(subHeader);
        card.add(Box.createVerticalStrut(20));

        // Username
        JLabel userLabel = new JLabel("Username");
        userLabel.setForeground(new Color(209, 213, 219));
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        userField = new JTextField();
        styleTextField(userField);

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setForeground(new Color(209, 213, 219));
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        passField = new JPasswordField();
        styleTextField(passField);

        // Error label
        errorLabel = new JLabel(" ");
        errorLabel.setForeground(new Color(248, 113, 113));
        errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        // Login Button
        JButton loginBtn = new JButton("Sign in");
        stylePrimaryButton(loginBtn);

        loginBtn.addActionListener(e -> doLogin());

        JLabel hint = new JLabel("Tip: default admin is admin / admin");
        hint.setForeground(new Color(148, 163, 184));
        hint.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        card.add(userLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(userField);
        card.add(Box.createVerticalStrut(14));
        card.add(passLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(passField);
        card.add(Box.createVerticalStrut(10));
        card.add(errorLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(loginBtn);
        card.add(Box.createVerticalStrut(8));
        card.add(hint);

        GridBagConstraints gbcCard = new GridBagConstraints();
        gbcCard.gridx = 0;
        gbcCard.gridy = 0;
        rightWrapper.add(card, gbcCard);

        root.add(leftPanel, BorderLayout.CENTER);
        root.add(rightWrapper, BorderLayout.EAST);

        getRootPane().setDefaultButton(loginBtn);

        setVisible(true);
    }

    // ---------------- LOGIN LOGIC ----------------

    private void doLogin() {
        String username = userField.getText().trim();
        String password = new String(passField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            showError("Please fill both fields.");
            return;
        }

        User user = AuthService.login(username, password);

        if (user == null) {
            showError("Invalid username or password.");
            passField.setText("");
            return;
        }

        // SUCCESS
        errorLabel.setText(" ");
        dispose();

        SwingUtilities.invokeLater(() -> new MainDashboard().setVisible(true));
    }

    private void showError(String msg) {
        errorLabel.setText(msg);
    }

    // ---------------- STYLING HELPERS ----------------

    private void styleTextField(JTextField field) {
        field.setBackground(new Color(15, 23, 42));
        field.setForeground(new Color(226, 232, 240));
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(55, 65, 81)),
                new EmptyBorder(8, 10, 8, 10)));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    }

    private void stylePrimaryButton(JButton button) {
        button.setFocusPainted(false);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(new EmptyBorder(10, 10, 10, 10));
        button.setBackground(new Color(56, 189, 248));

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Color normal = button.getBackground();
        Color hover = new Color(59, 130, 246);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(hover);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(normal);
            }
        });
    }

    // ---------------- BACKGROUND GRADIENT ----------------

    private static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

            int w = getWidth();
            int h = getHeight();

            Color c1 = new Color(15, 23, 42);
            Color c2 = new Color(30, 64, 175);
            Color c3 = new Color(147, 51, 234);

            GradientPaint gp1 = new GradientPaint(0, 0, c1, w, h / 2f, c2);
            g2.setPaint(gp1);
            g2.fillRect(0, 0, w, h);

            GradientPaint gp2 = new GradientPaint(0, h / 3f, new Color(0, 0, 0, 0), w, h, c3);
            g2.setPaint(gp2);
            g2.fillRect(0, 0, w, h);

            g2.dispose();
        }
    }
}
