package com.lostfound.ui;

import com.lostfound.chatbot.ChatBotBrain;
import com.lostfound.chatbot.IntentDetector;
import com.lostfound.chatbot.SpellCorrector;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ChatBotUI extends JPanel {

    private JTextField inputField;
    private JPanel chatPanel;
    private JScrollPane scrollPane;

    // ===== LIGHT FRIENDLY THEME =====
    private static final Color BG = new Color(255, 249, 230);
    private static final Color BOT_BUBBLE = new Color(255, 243, 189);
    private static final Color USER_BUBBLE = new Color(255, 213, 79);
    private static final Color TEXT_DARK = new Color(40, 40, 40);
    private static final Color TEXT_LIGHT = new Color(60, 60, 60);
    private static final Color BORDER = new Color(230, 194, 0);

    public ChatBotUI() {

        setLayout(new BorderLayout());
        setBackground(BG);

        // ===== HEADER =====
        JPanel header = new JPanel();
        header.setBackground(BG);
        header.setBorder(new EmptyBorder(20, 25, 10, 10));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("ChatBot Assistant");
        title.setForeground(TEXT_DARK);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        JLabel sub = new JLabel("Ask anything related to Lost & Found");
        sub.setForeground(new Color(90, 90, 90));
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        header.add(title);
        header.add(Box.createVerticalStrut(5));
        header.add(sub);

        add(header, BorderLayout.NORTH);

        // ===== CHAT AREA =====
        chatPanel = new JPanel();
        chatPanel.setLayout(new BoxLayout(chatPanel, BoxLayout.Y_AXIS));
        chatPanel.setBackground(BG);

        scrollPane = new JScrollPane(chatPanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER, 1));
        scrollPane.getViewport().setBackground(BG);
        scrollPane.getVerticalScrollBar().setUnitIncrement(14);

        add(scrollPane, BorderLayout.CENTER);

        // ===== INPUT BAR =====
        JPanel bottom = new JPanel(new BorderLayout(8, 0));
        bottom.setBackground(BG);
        bottom.setBorder(new EmptyBorder(12, 20, 20, 20));

        inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        inputField.setBackground(Color.WHITE);
        inputField.setBorder(BorderFactory.createLineBorder(BORDER, 2));

        JButton sendBtn = new JButton("Send");
        sendBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        sendBtn.setBackground(USER_BUBBLE);
        sendBtn.setForeground(TEXT_DARK);
        sendBtn.setBorder(BorderFactory.createLineBorder(BORDER, 2));

        sendBtn.addActionListener(e -> processMessage());
        inputField.addActionListener(e -> processMessage());

        bottom.add(inputField, BorderLayout.CENTER);
        bottom.add(sendBtn, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);

        // Initial bot message
        addBotMessage("Hello! How can I assist you today?");
    }

    // ===== ADD USER MESSAGE =====
    private void addUserMessage(String text) {
        JPanel bubble = new JPanel(new BorderLayout());
        bubble.setBackground(USER_BUBBLE);
        bubble.setBorder(new EmptyBorder(10, 15, 10, 15));
        bubble.setMaximumSize(new Dimension(650, Integer.MAX_VALUE));

        JLabel msg = new JLabel("<html>" + text + "</html>");
        msg.setForeground(TEXT_DARK);
        msg.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        bubble.add(msg);

        JPanel align = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        align.setBackground(BG);
        align.add(bubble);

        chatPanel.add(align);
        chatPanel.add(Box.createVerticalStrut(8));
        refreshChat();
    }

    // ===== ADD BOT MESSAGE =====
    private void addBotMessage(String text) {
        JPanel bubble = new JPanel(new BorderLayout());
        bubble.setBackground(BOT_BUBBLE);
        bubble.setBorder(new EmptyBorder(10, 15, 10, 15));
        bubble.setMaximumSize(new Dimension(650, Integer.MAX_VALUE));

        JLabel msg = new JLabel("<html>" + text + "</html>");
        msg.setForeground(TEXT_LIGHT);
        msg.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        bubble.add(msg);

        JPanel align = new JPanel(new FlowLayout(FlowLayout.LEFT));
        align.setBackground(BG);
        align.add(bubble);

        chatPanel.add(align);
        chatPanel.add(Box.createVerticalStrut(8));
        refreshChat();
    }

    private void refreshChat() {
        chatPanel.revalidate();
        chatPanel.repaint();

        SwingUtilities.invokeLater(() -> {
            scrollPane.getVerticalScrollBar().setValue(
                    scrollPane.getVerticalScrollBar().getMaximum());
        });
    }

    // ===== PROCESS USER INPUT (SAFE MODE) =====
    private void processMessage() {

        String input = inputField.getText().trim();
        if (input.isEmpty())
            return;

        addUserMessage(input);
        inputField.setText("");

        // FIXED — prevents crash
        String corrected = SpellCorrector.correct(input, new String[0]);

        var intent = IntentDetector.detect(corrected);
        String reply = ChatBotBrain.respond(intent, corrected);

        addBotMessage(reply);
    }
}
