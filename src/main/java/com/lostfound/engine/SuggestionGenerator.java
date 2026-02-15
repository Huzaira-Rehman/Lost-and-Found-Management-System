package com.lostfound.engine;

import com.lostfound.models.*;
import java.util.*;

public class SuggestionGenerator {

    public static List<FoundItem> suggestMatches(LostItem lost, List<FoundItem> foundItems) {
        List<FoundItem> suggestions = new ArrayList<>();

        for (FoundItem f : foundItems) {
            double score = ConfidenceCalculator.calculate(lost, f);

            if (score >= 40) { // threshold
                suggestions.add(f);
            }
        }

        return suggestions;
    }
}
