package com.lostfound.engine;

import com.lostfound.models.*;
import com.lostfound.notify.NotificationManager;
import com.lostfound.storage.FileHelper;

import java.time.LocalDate;
import java.util.*;

public class SmartMatchingEngine {

    private static final double DEFAULT_THRESHOLD_PERCENT = 60.0;

    public static void runMatching() {
        try {
            findAndSaveMatches(DEFAULT_THRESHOLD_PERCENT);
        } catch (Throwable t) {
            NotificationManager.notifyUser("Matching engine error: " + t.getMessage());
        }
    }

    private static void findAndSaveMatches(double thresholdPercent) {

        List<LostItem> lostList = FileHelper.getLostItems();
        List<FoundItem> foundList = FileHelper.getFoundItems();

        if (lostList == null || foundList == null) {
            return;
        }

        // Load existing matches (avoid duplicates)
        Set<String> existingPairs = new HashSet<>();
        try {
            List<MatchHistory> existing = FileHelper.getMatches();
            if (existing != null) {
                for (MatchHistory m : existing) {
                    if (m != null &&
                            m.getLostId() != null && !m.getLostId().isEmpty() &&
                            m.getFoundId() != null && !m.getFoundId().isEmpty()) {

                        existingPairs.add(key(m.getLostId(), m.getFoundId()));
                    }
                }
            }
        } catch (Throwable ignore) {
        }

        // MAIN MATCHING LOOP
        for (LostItem lost : lostList) {
            if (lost == null || lost.getId() == null || lost.getId().isEmpty())
                continue;

            for (FoundItem found : foundList) {
                if (found == null || found.getId() == null || found.getId().isEmpty())
                    continue;

                // Compute fuzzy match score
                double score = ConfidenceCalculator.calculate(lost, found);

                if (score >= thresholdPercent) {

                    String pairKey = key(lost.getId(), found.getId());

                    if (existingPairs.contains(pairKey)) {
                        continue; // already saved before
                    }

                    // Build match history record
                    MatchHistory match = new MatchHistory(
                            lost.getId(),
                            found.getId(),
                            score,
                            LocalDate.now().toString());

                    // Try saving
                    try {
                        FileHelper.saveMatch(match);
                    } catch (Throwable t) {
                        NotificationManager.notifyUser("Match save failed: " + t.getMessage());
                        continue;
                    }

                    // Mark as saved
                    existingPairs.add(pairKey);

                    // Send notification (optional)
                    try {
                        NotificationManager.notifyUser(
                                "Match found: Lost '" + safe(lost.getName()) +
                                        "' ↔ Found '" + safe(found.getName()) +
                                        "' (score: " + String.format("%.1f", score) + "%)");
                    } catch (Throwable ignore) {
                    }
                }
            }
        }
    }

    private static String key(String a, String b) {
        return a + "||" + b;
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}
