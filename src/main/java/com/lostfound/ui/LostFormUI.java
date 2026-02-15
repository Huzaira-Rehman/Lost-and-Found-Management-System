package com.lostfound.ui;

import com.lostfound.models.LostItem;
import com.lostfound.storage.FileHelper;
import com.lostfound.engine.SmartMatchingEngine;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;

public class LostFormUI extends JPanel {

    private JTextField nameField;
    private JTextArea descArea;
    private JComboBox<String> categoryBox;
    private JTextField dateField;
    private JTextField locField;
    private JTextField reporterNameField;
    private JTextField reporterEmailField;
    private JTextField imageField;

    private static final Color CARD_BG = Color.WHITE;
    private static final Color FIELD_BG = Color.WHITE;
    private static final Color BORDER = new Color(217, 217, 217);
    private static final Color LABEL = new Color(40, 45, 55);
    private static final Color TEXT = new Color(28, 34, 44);
    private static final Color GOLD = new Color(234, 179, 8);
    private static final Color GOLD_GLOW = new Color(234, 179, 8, 40);
    private static final Color SHADOW = new Color(0, 0, 0, 40);

    public LostFormUI() {

        setLayout(new BorderLayout());
        setOpaque(false);

        JPanel center = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(15, 23, 42),
                        getWidth(), getHeight(), new Color(6, 12, 24));

                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        center.setOpaque(false);
        add(center, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);

        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int arc = 28;
                int w = getWidth();
                int h = getHeight();

                g2.setColor(SHADOW);
                g2.fillRoundRect(6, 8, w - 12, h - 12, arc, arc);

                g2.setColor(GOLD_GLOW);
                g2.fillRoundRect(-3, -3, w + 6, h + 6, arc + 6, arc + 6);

                g2.setColor(CARD_BG);
                g2.fillRoundRect(0, 0, w, h, arc, arc);

                g2.setStroke(new BasicStroke(1.8f));
                g2.setColor(GOLD);
                g2.drawRoundRect(1, 1, w - 3, h - 3, arc, arc);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        card.setOpaque(false);
        card.setPreferredSize(new Dimension(1100, 460));
        card.setBorder(new EmptyBorder(30, 44, 30, 44));

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Report Lost Item");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(TEXT);

        JLabel sub = new JLabel("Add details to help recover the item faster.");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        sub.setForeground(new Color(95, 95, 95));

        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(sub);

        card.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);

        GridBagConstraints f = new GridBagConstraints();
        f.insets = new Insets(12, 10, 12, 10);
        f.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        f.gridx = 0;
        f.gridy = row;
        form.add(makeLabel("Item name"), f);
        f.gridx = 1;
        nameField = new JTextField();
        styleField(nameField);
        form.add(nameField, f);
        row++;

        f.gridx = 0;
        f.gridy = row;
        form.add(makeLabel("Description"), f);

        f.gridx = 1;
        descArea = new JTextArea(4, 20);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setBackground(FIELD_BG);
        descArea.setForeground(TEXT);
        descArea.setCaretColor(TEXT);
        descArea.setBorder(BorderFactory.createLineBorder(BORDER));

        JScrollPane scroll = new JScrollPane(descArea);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        form.add(scroll, f);
        row++;

        f.gridx = 0;
        f.gridy = row;
        form.add(makeLabel("Category"), f);

        f.gridx = 1;
        categoryBox = new JComboBox<>(new String[] {
                "Electronics", "Documents", "Wallet / Purse",
                "Clothing", "Bag", "Accessories", "Other"
        });
        styleCombo(categoryBox);
        form.add(categoryBox, f);
        row++;

        f.gridx = 0;
        f.gridy = row;
        form.add(makeLabel("Date lost"), f);

        f.gridx = 1;
        dateField = new JTextField(LocalDate.now().toString());
        styleField(dateField);
        form.add(dateField, f);
        row++;

        f.gridx = 0;
        f.gridy = row;
        form.add(makeLabel("Location"), f);

        f.gridx = 1;
        locField = new JTextField();
        styleField(locField);
        form.add(locField, f);
        row++;

        f.gridx = 0;
        f.gridy = row;
        form.add(makeLabel("Your name"), f);

        f.gridx = 1;
        reporterNameField = new JTextField();
        styleField(reporterNameField);
        form.add(reporterNameField, f);
        row++;

        f.gridx = 0;
        f.gridy = row;
        form.add(makeLabel("Email / contact"), f);

        f.gridx = 1;
        reporterEmailField = new JTextField();
        styleField(reporterEmailField);
        form.add(reporterEmailField, f);
        row++;

        f.gridx = 0;
        f.gridy = row;
        form.add(makeLabel("Image path (optional)"), f);

        f.gridx = 1;
        JPanel imgRow = new JPanel(new BorderLayout(8, 0));
        imgRow.setOpaque(false);

        imageField = new JTextField();
        styleField(imageField);

        JButton browse = new JButton("Browse");
        browse.setBackground(Color.WHITE);
        browse.setForeground(TEXT);
        browse.setBorder(BorderFactory.createLineBorder(BORDER));
        browse.addActionListener(e -> chooseImage());

        imgRow.add(imageField, BorderLayout.CENTER);
        imgRow.add(browse, BorderLayout.EAST);

        form.add(imgRow, f);
        row++;

        card.add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.setOpaque(false);

        JButton clearBtn = new JButton("Clear");
        clearBtn.setBackground(Color.WHITE);
        clearBtn.setForeground(TEXT);
        clearBtn.setBorder(BorderFactory.createLineBorder(BORDER));

        JButton saveBtn = new JButton("Submit lost item");
        saveBtn.setBackground(GOLD);
        saveBtn.setForeground(Color.BLACK);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveBtn.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));

        clearBtn.addActionListener(e -> clearForm());
        saveBtn.addActionListener(e -> saveLostItem());

        buttons.add(clearBtn);
        buttons.add(saveBtn);

        card.add(buttons, BorderLayout.SOUTH);

        wrapper.add(card, BorderLayout.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        center.add(wrapper, gbc);
    }

    private JLabel makeLabel(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(LABEL);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        return l;
    }

    private void styleField(JTextField f) {
        f.setBackground(FIELD_BG);
        f.setForeground(TEXT);
        f.setCaretColor(TEXT);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(8, 10, 8, 10)));
    }

    private void styleCombo(JComboBox<?> c) {
        c.setBackground(FIELD_BG);
        c.setForeground(TEXT);
        c.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        c.setBorder(BorderFactory.createLineBorder(BORDER));
    }

    private void chooseImage() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            imageField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void clearForm() {
        nameField.setText("");
        descArea.setText("");
        categoryBox.setSelectedIndex(0);
        dateField.setText(LocalDate.now().toString());
        locField.setText("");
        reporterNameField.setText("");
        reporterEmailField.setText("");
        imageField.setText("");
    }

    private void saveLostItem() {

        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Item name is required.");
            return;
        }

        LostItem item = new LostItem(
                "L_" + System.currentTimeMillis(),
                nameField.getText().trim(),
                descArea.getText().trim(),
                categoryBox.getSelectedItem().toString(),
                dateField.getText().trim(),
                locField.getText().trim(),
                imageField.getText().trim(),
                reporterNameField.getText().trim(),
                reporterEmailField.getText().trim());

        FileHelper.saveLostItem(item);
        JOptionPane.showMessageDialog(this, "Lost item saved successfully.");

        // ⭐ IMPORTANT — RUN MATCHING ENGINE ⭐
        SmartMatchingEngine.runMatching();

        clearForm();
    }
}
