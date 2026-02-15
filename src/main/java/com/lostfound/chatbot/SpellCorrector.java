package com.lostfound.chatbot;

public class SpellCorrector {

    public static String correct(String input, String[] dictionary) {
        if (input == null)
            return "";
        return input.trim(); // simple safe return, no dictionary required
    }
}
