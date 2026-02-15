package com.lostfound.notify;

import com.lostfound.storage.FileHelper;

import java.time.LocalDate;
import java.util.List;

public class NotificationManager {

    // Save notification text for logs
    public static void save(String message) {
        String note = LocalDate.now() + " : " + message;
        FileHelper.saveNotification(note);
    }

    // Show popup + save log
    public static void notifyUser(String message) {
        NotificationPopup.show(message);
        save(message);
    }

    // Load notification history
    public static List<String> getAll() {
        return FileHelper.getNotifications();
    }
}
