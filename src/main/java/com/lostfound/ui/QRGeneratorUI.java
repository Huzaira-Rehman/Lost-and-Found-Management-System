package com.lostfound.ui;

import com.lostfound.qr.QRManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;

public class QRGeneratorUI extends JPanel {

    private JLabel previewImage;

    public QRGeneratorUI() {

        setLayout(new BorderLayout());

        // VERY LIGHT BLUE BACKGROUND (almost white)
        setBackground(new Color(235, 245, 255));

        // HEADER
        JLabel title = new JLabel("QR Code Generator");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(new Color(255, 200, 40));

        JLabel subtitle = new JLabel("Create QR codes for your items quickly");
        subtitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        subtitle.setForeground(Color.BLACK);

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(new EmptyBorder(25, 20, 20, 20));
        header.add(title);
        header.add(Box.createVerticalStrut(8));
        header.add(subtitle);

        add(header, BorderLayout.NORTH);

        // CENTER AREA
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        // LEFT-ALIGNED LABEL
        JLabel lbl = new JLabel("Enter Item ID:");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lbl.setForeground(Color.BLACK);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        // LEFT-ALIGNED TEXT FIELD
        JTextField input = new JTextField();
        input.setMaximumSize(new Dimension(380, 38));
        input.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        input.setBackground(Color.WHITE);
        input.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        input.setAlignmentX(Component.LEFT_ALIGNMENT);

        center.add(lbl);
        center.add(Box.createVerticalStrut(10));
        center.add(input);
        center.add(Box.createVerticalStrut(25));

        // QR PREVIEW BOX
        JPanel preview = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setColor(new Color(255, 200, 40));
                g2.setStroke(new BasicStroke(4f));
                g2.drawRoundRect(5, 5, getWidth() - 10, getHeight() - 10, 18, 18);

                g2.dispose();
            }
        };

        preview.setOpaque(false);
        preview.setPreferredSize(new Dimension(250, 300));
        preview.setMaximumSize(new Dimension(250, 300));
        preview.setLayout(new BorderLayout());

        previewImage = new JLabel("QR Preview");
        previewImage.setForeground(Color.GRAY);
        previewImage.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        previewImage.setHorizontalAlignment(SwingConstants.CENTER);

        preview.add(previewImage, BorderLayout.CENTER);
        center.add(preview);

        add(center, BorderLayout.CENTER);

        // BUTTON
        JButton generateBtn = new JButton("Generate QR");
        generateBtn.setFont(new Font("Segoe UI", Font.BOLD, 17));
        generateBtn.setBackground(new Color(255, 214, 80));
        generateBtn.setForeground(Color.BLACK);
        generateBtn.setFocusPainted(false);
        generateBtn.setBorder(BorderFactory.createEmptyBorder(8, 25, 8, 25));

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.add(generateBtn);

        add(footer, BorderLayout.SOUTH);

        // ACTION
        generateBtn.addActionListener(e -> {

            String text = input.getText().trim();
            if (text.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Item ID first.");
                return;
            }

            try {

                String path = QRManager.createQRForItem(text);

                if (path != null) {

                    File qrFile = new File(path);

                    if (qrFile.exists()) {

                        ImageIcon icon = new ImageIcon(qrFile.getAbsolutePath());

                        Image scaled = icon.getImage()
                                .getScaledInstance(230, 230, Image.SCALE_SMOOTH);

                        previewImage.setText("");
                        previewImage.setIcon(new ImageIcon(scaled));

                    } else {
                        JOptionPane.showMessageDialog(this, "QR file not found.");
                    }

                } else {
                    JOptionPane.showMessageDialog(this, "Unable to generate QR.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error generating QR.");
            }
        });
    }
}
