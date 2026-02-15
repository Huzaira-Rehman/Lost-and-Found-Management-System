package com.lostfound.admin;

import com.lostfound.models.*;
import com.lostfound.storage.FileHelper;
import java.util.*;

public class AnalyticsData {

    public static int getTotalLost() {
        return FileHelper.getLostItems().size();
    }

    public static int getTotalFound() {
        return FileHelper.getFoundItems().size();
    }

    public static int getTotalMatches() {
        return FileHelper.getMatchHistory().size();
    }

    public static double getMatchRate() {
        int lost = getTotalLost();
        int matches = getTotalMatches();

        if (lost == 0)
            return 0;
        return (matches * 100.0) / lost;
    }

    public static Map<String, Integer> getCategoryStats() {
        Map<String, Integer> stats = new HashMap<>();

        for (LostItem item : FileHelper.getLostItems()) {
            stats.merge(item.getCategory(), 1, Integer::sum);
        }
        return stats;
    }
}
