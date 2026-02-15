package com.lostfound.chatbot;

import javax.swing.*;
import java.awt.*;

public class ChatBotUI extends JFrame {

    private JTextArea chatArea;
    private JTextField input;

    public ChatBotUI() {

        setTitle("Lost & Found Chat Assistant");
        setSize(500, 550);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // CHAT DISPLAY AREA
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        chatArea.setBackground(new Color(255, 249, 230));
        chatArea.setForeground(new Color(50, 50, 50));

        JScrollPane scroll = new JScrollPane(chatArea);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        add(scroll, BorderLayout.CENTER);

        // INPUT FIELD
        input = new JTextField();
        input.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        input.setBorder(BorderFactory.createLineBorder(new Color(230, 194, 0), 2));
        input.setBackground(Color.WHITE);

        input.addActionListener(e -> processMessage());

        add(input, BorderLayout.SOUTH);

        // Initial greeting
        appendBotMessage("Hello! 😊 How can I assist you today?");
    }

    // PROCESS USER MESSAGE
    private void processMessage() {

        String msg = input.getText().trim();
        if (msg.isEmpty())
            return;

        appendUserMessage(msg);
        input.setText("");

        // No dictionary → fully safe
        String corrected = SpellCorrector.correct(msg, null);

        // Detect intent
        IntentType intent = IntentDetector.detect(corrected);

        // Get reply
        String reply = ChatBotBrain.respond(intent, corrected);

        appendBotMessage(reply);
    }

    // USER MESSAGE BUBBLE
    private void appendUserMessage(String text) {
        chatArea.append("You: " + text + "\n");
    }

    // BOT MESSAGE BUBBLE
    private void appendBotMessage(String text) {
        chatArea.append("Bot: " + text + "\n\n");
    }

    // OPEN WINDOW
    public static void open() {
        new ChatBotUI().setVisible(true);
    }
}
