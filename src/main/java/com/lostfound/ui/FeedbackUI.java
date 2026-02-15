package com.lostfound.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FeedbackUI extends JPanel {

    private int selectedStars = 0;
    private JLabel[] stars = new JLabel[5];
    private JTextArea messageBox;

    // THEME COLORS
    private final Color BG = new Color(6, 12, 24); // dark background
    private final Color CARD = new Color(18, 27, 39); // card background
    private final Color GOLD = new Color(234, 179, 8); // gold
    private final Color GOLD_SOFT = new Color(234, 179, 8, 100);
    private final Color TEXT = new Color(240, 240, 245);
    private final Color SUB = new Color(150, 160, 170);
    private final Color FIELD_BG = new Color(25, 32, 48);

    public FeedbackUI() {

        setLayout(new BorderLayout());
        setBackground(BG);

        // ---------- HEADER ----------
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(30, 35, 15, 20));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Feedback");
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));
        title.setForeground(TEXT);

        JLabel sub = new JLabel("We’d love to hear your thoughts — help us improve!");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        sub.setForeground(SUB);

        header.add(title);
        header.add(Box.createVerticalStrut(8));
        header.add(sub);

        add(header, BorderLayout.NORTH);

        // ---------- CARD ----------
        JPanel card = new JPanel();
        card.setBackground(CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GOLD, 2),
                new EmptyBorder(30, 30, 30, 30)));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        // ⭐ STAR RATING PANEL
        JLabel rateLabel = new JLabel("Rate your experience");
        rateLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        rateLabel.setForeground(TEXT);

        JPanel starPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        starPanel.setOpaque(false);

        for (int i = 0; i < 5; i++) {
            JLabel star = new JLabel("★");
            star.setFont(new Font("Segoe UI", Font.BOLD, 42));
            star.setForeground(new Color(120, 120, 120));

            final int index = i + 1;

            star.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    highlightStars(index);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    highlightStars(selectedStars);
                }

                @Override
                public void mouseClicked(MouseEvent e) {
                    selectedStars = index;
                    highlightStars(selectedStars);
                }
            });

            stars[i] = star;
            starPanel.add(star);
        }

        // ⭐ MESSAGE BOX
        JLabel msgLabel = new JLabel("Write your feedback");
        msgLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        msgLabel.setForeground(TEXT);

        messageBox = new JTextArea(6, 30);
        messageBox.setLineWrap(true);
        messageBox.setWrapStyleWord(true);
        messageBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        messageBox.setForeground(TEXT);
        messageBox.setBackground(FIELD_BG);
        messageBox.setCaretColor(TEXT);
        messageBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(55, 65, 81)),
                new EmptyBorder(10, 10, 10, 10)));

        JScrollPane scroll = new JScrollPane(messageBox);
        scroll.setBorder(null);

        // ⭐ SUBMIT BUTTON
        JButton submit = new JButton("Submit Feedback");
        submit.setFont(new Font("Segoe UI", Font.BOLD, 16));
        submit.setBackground(GOLD);
        submit.setForeground(Color.BLACK);
        submit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        submit.setBorder(new EmptyBorder(12, 22, 12, 22));

        submit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                submit.setBackground(GOLD_SOFT);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                submit.setBackground(GOLD);
            }
        });

        submit.addActionListener(e -> handleSubmit());

        // ---------- ADD TO CARD ----------
        card.add(rateLabel);
        card.add(starPanel);
        card.add(Box.createVerticalStrut(20));
        card.add(msgLabel);
        card.add(scroll);
        card.add(Box.createVerticalStrut(20));
        card.add(submit);

        // CENTER WRAPPER
        JPanel centerWrap = new JPanel(new BorderLayout());
        centerWrap.setOpaque(false);
        centerWrap.setBorder(new EmptyBorder(20, 40, 40, 40));
        centerWrap.add(card, BorderLayout.NORTH);

        add(centerWrap, BorderLayout.CENTER);
    }

    // ⭐ Change star colors
    private void highlightStars(int count) {
        for (int i = 0; i < stars.length; i++) {
            if (i < count)
                stars[i].setForeground(new Color(255, 200, 40)); // gold
            else
                stars[i].setForeground(new Color(120, 120, 120)); // gray
        }
    }

    // ⭐ SUBMIT HANDLER
    private void handleSubmit() {
        if (selectedStars == 0) {
            JOptionPane.showMessageDialog(this, "Please select a star rating first.");
            return;
        }

        String msg = messageBox.getText().trim();
        if (msg.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please write a short feedback message.");
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Thank you for your feedback!\n⭐ Rating: " + selectedStars + "\n\n" + msg,
                "Submitted",
                JOptionPane.INFORMATION_MESSAGE);

        // Clear fields
        selectedStars = 0;
        highlightStars(0);
        messageBox.setText("");
    }
}
