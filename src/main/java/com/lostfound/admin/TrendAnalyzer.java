package com.lostfound.admin;

import com.lostfound.models.*;
import com.lostfound.storage.FileHelper;

import java.time.LocalDate;
import java.util.*;

public class TrendAnalyzer {

    public static int getLostItemsToday() {
        int count = 0;
        for (LostItem item : FileHelper.getLostItems()) {
            if (item.getDate().equals(LocalDate.now().toString()))
                count++;
        }
        return count;
    }

    public static int getFoundItemsToday() {
        int count = 0;
        for (FoundItem item : FileHelper.getFoundItems()) {
            if (item.getDate().equals(LocalDate.now().toString()))
                count++;
        }
        return count;
    }
}
