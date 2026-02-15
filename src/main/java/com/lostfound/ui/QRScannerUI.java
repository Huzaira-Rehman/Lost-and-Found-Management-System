package com.lostfound.ui;

import com.lostfound.qr.QRManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;

public class QRScannerUI extends JPanel {

    private JLabel previewImage;

    public QRScannerUI() {

        setLayout(new BorderLayout());
        setBackground(new Color(235, 245, 255));

        // HEADER
        JLabel title = new JLabel("QR Code Scanner");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(new Color(255, 200, 40));

        JLabel subtitle = new JLabel("Scan item QR codes for quick identification");
        subtitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        subtitle.setForeground(Color.BLACK);

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(new EmptyBorder(25, 20, 15, 20));
        header.add(title);
        header.add(subtitle);

        add(header, BorderLayout.NORTH);

        // PREVIEW BOX
        JPanel previewBox = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setColor(new Color(255, 200, 40));
                g2.setStroke(new BasicStroke(4f));
                g2.drawRoundRect(20, 20, getWidth() - 40, getHeight() - 40, 20, 20);

                g2.dispose();
            }
        };

        previewBox.setOpaque(false);
        previewBox.setPreferredSize(new Dimension(500, 300));
        previewBox.setLayout(new BorderLayout());

        previewImage = new JLabel("Camera Preview Placeholder");
        previewImage.setHorizontalAlignment(SwingConstants.CENTER);
        previewImage.setForeground(Color.GRAY);
        previewImage.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        previewBox.add(previewImage, BorderLayout.CENTER);
        add(previewBox, BorderLayout.CENTER);

        // BUTTON
        JButton scanBtn = new JButton("Start Scanner");
        scanBtn.setFont(new Font("Segoe UI", Font.BOLD, 17));
        scanBtn.setBackground(new Color(255, 214, 80));
        scanBtn.setForeground(Color.BLACK);
        scanBtn.setFocusPainted(false);

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.add(scanBtn);
        add(footer, BorderLayout.SOUTH);

        // ACTION → OPEN FILE CHOOSER + SCAN QR
        scanBtn.addActionListener(e -> {

            try {
                JFileChooser chooser = new JFileChooser();
                int result = chooser.showOpenDialog(this);

                if (result != JFileChooser.APPROVE_OPTION) {
                    return;
                }

                File img = chooser.getSelectedFile();

                // SHOW IMAGE PREVIEW
                ImageIcon icon = new ImageIcon(img.getAbsolutePath());
                Image scaled = icon.getImage().getScaledInstance(260, 260, Image.SCALE_SMOOTH);
                previewImage.setText("");
                previewImage.setIcon(new ImageIcon(scaled));

                // SCAN QR
                String scannedText = QRManager.scanQR(img.getAbsolutePath());

                JOptionPane.showMessageDialog(
                        this,
                        "Scan Result: " + scannedText,
                        "QR Result",
                        JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error scanning QR.");
            }
        });
    }
}
