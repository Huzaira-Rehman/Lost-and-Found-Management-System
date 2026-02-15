package com.lostfound.ui;

import com.lostfound.models.User;
import com.lostfound.storage.FileHelper;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class UserProfileUI extends JPanel {

    // LIGHT CONTRAST THEME (Beautiful + Clean)
    private static final Color BG = new Color(245, 240, 220); // light cream
    private static final Color CARD_BG = new Color(255, 255, 250);
    private static final Color ACCENT = new Color(234, 179, 8); // gold
    private static final Color TEXT = new Color(30, 30, 30);
    private static final Color SUBTEXT = new Color(90, 90, 90);
    private static final Color FIELD_BG = new Color(255, 255, 255);
    private static final Color FIELD_BORDER = new Color(210, 210, 210);

    private JTextField nameField, usernameField, emailField, phoneField, roleField, lastLoginField;
    private JPasswordField passwordField;

    private JButton editBtn, saveBtn, cancelBtn;

    private User snapshot;

    public UserProfileUI() {

        setLayout(new BorderLayout());
        setBackground(new Color(6, 12, 24)); // match dashboard background

        // ---------------------------------------------------------
        // HEADER
        // ---------------------------------------------------------
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(25, 30, 15, 30));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("User Profile");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Manage your account details and security");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitle.setForeground(new Color(180, 190, 200));

        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitle);

        add(header, BorderLayout.NORTH);

        // ---------------------------------------------------------
        // CENTER AREA (card)
        // ---------------------------------------------------------
        JPanel root = new JPanel(new GridBagLayout());
        root.setOpaque(false);
        add(root, BorderLayout.CENTER);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.anchor = GridBagConstraints.NORTH;
        c.insets = new Insets(10, 0, 30, 0);

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ACCENT, 2),
                new EmptyBorder(22, 26, 26, 26)));
        card.setPreferredSize(new Dimension(920, 520)); // perfect size fit

        root.add(card, c);

        // ---------------- TOP ROW ----------------
        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);

        JLabel cardTitle = new JLabel("Account details");
        cardTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        cardTitle.setForeground(TEXT);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnRow.setOpaque(false);

        editBtn = makeGoldButton("Edit");
        saveBtn = makeGoldButton("Save");
        cancelBtn = makeGhostButton("Cancel");

        saveBtn.setVisible(false);
        cancelBtn.setVisible(false);

        btnRow.add(editBtn);
        btnRow.add(saveBtn);
        btnRow.add(cancelBtn);

        topRow.add(cardTitle, BorderLayout.WEST);
        topRow.add(btnRow, BorderLayout.EAST);

        card.add(topRow, BorderLayout.NORTH);

        // ---------------- FORM GRID ----------------
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        card.add(form, BorderLayout.CENTER);

        GridBagConstraints f = new GridBagConstraints();
        f.insets = new Insets(6, 6, 6, 6);
        f.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        nameField = makeField();
        usernameField = makeField();
        emailField = makeField();
        phoneField = makeField();
        passwordField = new JPasswordField();
        styleField(passwordField);

        roleField = makeField();
        lastLoginField = makeField();

        usernameField.setEditable(false);
        roleField.setEditable(false);
        lastLoginField.setEditable(false);

        addRow(form, f, row++, "Full Name", nameField);
        addRow(form, f, row++, "Username", usernameField);
        addRow(form, f, row++, "Email", emailField);
        addRow(form, f, row++, "Phone", phoneField);
        addRow(form, f, row++, "Password (change)", passwordField);
        addRow(form, f, row++, "Role", roleField);
        addRow(form, f, row++, "Last login", lastLoginField);

        // FOOTER hint
        JLabel hint = new JLabel("Tip: Click Edit to change fields. Username & Role cannot be changed.");
        hint.setForeground(SUBTEXT);
        hint.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        hint.setBorder(new EmptyBorder(10, 0, 0, 0));

        card.add(hint, BorderLayout.SOUTH);

        // LOAD USER
        loadUser();
        wireActions();
    }

    // -----------------------------------------------------------
    // UI ELEMENT HELPERS
    // -----------------------------------------------------------
    private JTextField makeField() {
        JTextField f = new JTextField();
        styleField(f);
        return f;
    }

    private void styleField(JTextField f) {
        f.setPreferredSize(new Dimension(260, 38)); // perfect height
        f.setBackground(FIELD_BG);
        f.setForeground(TEXT);
        f.setCaretColor(Color.BLACK);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(FIELD_BORDER),
                new EmptyBorder(6, 10, 6, 10)));
    }

    private JButton makeGoldButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(ACCENT);
        b.setForeground(Color.BLACK);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setBorder(new EmptyBorder(6, 16, 6, 16));
        b.setFocusPainted(false);
        return b;
    }

    private JButton makeGhostButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(new Color(255, 255, 250));
        b.setForeground(new Color(80, 80, 80));
        b.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        b.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return b;
    }

    private void addRow(JPanel form, GridBagConstraints f, int row, String label, JComponent field) {
        f.gridx = 0;
        f.gridy = row;
        f.weightx = 0;
        form.add(makeLabel(label), f);

        f.gridx = 1;
        f.weightx = 1;
        form.add(field, f);
    }

    private JLabel makeLabel(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(SUBTEXT);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return l;
    }

    // -----------------------------------------------------------
    // LOAD + SAVE USER
    // -----------------------------------------------------------
    private void loadUser() {
        try {
            List<User> users = FileHelper.getUsers();
            if (users == null || users.isEmpty())
                return;

            User u = users.get(0);
            snapshot = copy(u);

            nameField.setText(u.getName());
            usernameField.setText(u.getUsername());
            emailField.setText(u.getEmail());
            phoneField.setText(u.getPhone());
            roleField.setText(u.getRole() != null ? u.getRole().name() : "");
            lastLoginField.setText(u.getLastLogin() != null ? u.getLastLogin() : "");

        } catch (Exception ignored) {
        }
    }

    private User copy(User u) {
        User c = new User(
                u.getId(),
                u.getName(),
                u.getUsername(),
                u.getPassword(),
                u.getRole(),
                u.getEmail(),
                u.getPhone());
        try {
            c.setLastLogin(u.getLastLogin());
        } catch (Exception ignored) {
        }
        return c;
    }

    // -----------------------------------------------------------
    // BUTTON ACTIONS
    // -----------------------------------------------------------
    private void wireActions() {

        editBtn.addActionListener(e -> {
            setEditable(true);
            editBtn.setVisible(false);
            saveBtn.setVisible(true);
            cancelBtn.setVisible(true);
        });

        cancelBtn.addActionListener(e -> {
            if (snapshot != null) {
                nameField.setText(snapshot.getName());
                emailField.setText(snapshot.getEmail());
                phoneField.setText(snapshot.getPhone());
                passwordField.setText("");
            }
            setEditable(false);
            editBtn.setVisible(true);
            saveBtn.setVisible(false);
            cancelBtn.setVisible(false);
        });

        saveBtn.addActionListener(e -> {

            try {
                List<User> users = FileHelper.getUsers();
                if (users == null || users.isEmpty())
                    return;

                User u = users.get(0);
                u.setName(nameField.getText().trim());
                u.setEmail(emailField.getText().trim());
                u.setPhone(phoneField.getText().trim());

                String newPass = new String(passwordField.getPassword()).trim();
                if (!newPass.isEmpty())
                    u.setPassword(newPass);

                FileHelper.saveUsers(users);

                snapshot = copy(u);

                setEditable(false);
                editBtn.setVisible(true);
                saveBtn.setVisible(false);
                cancelBtn.setVisible(false);

                JOptionPane.showMessageDialog(this, "Profile updated successfully!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Failed to save profile: " + ex.getMessage());
            }
        });
    }

    private void setEditable(boolean on) {
        nameField.setEditable(on);
        emailField.setEditable(on);
        phoneField.setEditable(on);
        passwordField.setEditable(on);
    }
}
