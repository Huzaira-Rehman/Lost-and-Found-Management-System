package com.lostfound.reports;

import com.lostfound.models.*;
import com.lostfound.storage.FileHelper;

import java.util.List;

public class ReportBuilder {

    public static List<LostItem> getLostReport() {
        return FileHelper.getLostItems();
    }

    public static List<FoundItem> getFoundReport() {
        return FileHelper.getFoundItems();
    }

    public static List<MatchHistory> getMatchReport() {
        return FileHelper.getMatches();
    }
}
