package com.lostfound.engine;

public class FuzzyMatcher {

    // Better similarity: token-based + character overlap
    public static double similarity(String a, String b) {

        if (a == null || b == null)
            return 0.0;

        a = a.trim().toLowerCase();
        b = b.trim().toLowerCase();

        if (a.isEmpty() || b.isEmpty())
            return 0.0;

        // If exact match → return 1.0
        if (a.equals(b))
            return 1.0;

        // Word match score
        String[] aw = a.split(" ");
        String[] bw = b.split(" ");

        int wordMatches = 0;

        for (String w1 : aw) {
            for (String w2 : bw) {
                if (w1.equals(w2)) {
                    wordMatches++;
                }
            }
        }

        double wordScore = (double) wordMatches / Math.max(aw.length, bw.length);

        // Character overlap score
        int matches = 0;
        for (char c : a.toCharArray()) {
            if (b.indexOf(c) != -1)
                matches++;
        }

        double charScore = (double) matches / Math.max(a.length(), b.length());

        // Weighted final result
        return (wordScore * 0.6) + (charScore * 0.4);
    }
}
