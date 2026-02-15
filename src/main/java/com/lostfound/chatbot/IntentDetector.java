package com.lostfound.chatbot;

public class IntentDetector {

    public static IntentType detect(String msg) {

        if (msg == null || msg.isEmpty()) {
            return IntentType.UNKNOWN;
        }

        msg = msg.toLowerCase();

        if (msg.contains("hello") || msg.contains("hi") || msg.contains("hey")) {
            return IntentType.GREETING;
        }

        if (msg.contains("help") || msg.contains("what to do") || msg.contains("guide")) {
            return IntentType.HELP;
        }

        if (msg.contains("lost") || msg.contains("report lost") || msg.contains("I lost")) {
            return IntentType.LOST_ITEM_PROCESS;
        }

        if (msg.contains("found") || msg.contains("I found") || msg.contains("report found")) {
            return IntentType.FOUND_ITEM_PROCESS;
        }

        if (msg.contains("login") || msg.contains("account")) {
            return IntentType.HOW_TO_LOGIN;
        }

        return IntentType.UNKNOWN;
    }
}
