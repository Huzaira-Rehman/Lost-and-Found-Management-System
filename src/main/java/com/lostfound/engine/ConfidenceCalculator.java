package com.lostfound.engine;

import com.lostfound.models.LostItem;
import com.lostfound.models.FoundItem;

public class ConfidenceCalculator {

    public static double calculate(LostItem lost, FoundItem found) {

        // Clean text (important!)
        String lostName = safe(lost.getName());
        String foundName = safe(found.getName());

        String lostDesc = safe(lost.getDescription());
        String foundDesc = safe(found.getDescription());

        // Fuzzy match (0–1)
        double nameScore = FuzzyMatcher.similarity(lostName, foundName);
        double descScore = FuzzyMatcher.similarity(lostDesc, foundDesc);

        // Category direct match
        double categoryScore = 0.0;
        if (!lost.getCategory().isEmpty() && !found.getCategory().isEmpty()) {
            categoryScore = lost.getCategory().equalsIgnoreCase(found.getCategory()) ? 1.0 : 0.0;
        }

        // Weighted score
        double finalScore = (nameScore * 0.6) +
                (descScore * 0.3) +
                (categoryScore * 0.1);

        return finalScore * 100;
    }

    private static String safe(String s) {
        if (s == null)
            return "";
        return s.trim().toLowerCase();
    }
}
