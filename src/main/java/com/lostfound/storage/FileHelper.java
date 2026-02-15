package com.lostfound.storage;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lostfound.image.ImageFile;
import com.lostfound.models.*;
import com.lostfound.qr.QRHistory;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileHelper {

    private static final Gson gson = new Gson();

    // ---------------------------
    // GENERIC JSON HANDLING
    // ---------------------------

    private static <T> List<T> readList(String filePath, Type type) {
        try (FileReader reader = new FileReader(filePath)) {
            List<T> list = gson.fromJson(reader, type);
            return list != null ? list : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    private static <T> void writeList(String filePath, List<T> list) {
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(list, writer);
        } catch (IOException e) {
            System.out.println("Error writing file: " + filePath);
        }
    }

    // ---------------------------
    // LOST ITEMS
    // ---------------------------

    public static void saveLostItem(LostItem item) {
        Type type = new TypeToken<List<LostItem>>() {
        }.getType();
        List<LostItem> list = readList(DataPaths.LOST_ITEMS_FILE, type);
        list.add(item);
        writeList(DataPaths.LOST_ITEMS_FILE, list);
    }

    public static List<LostItem> getLostItems() {
        Type type = new TypeToken<List<LostItem>>() {
        }.getType();
        return readList(DataPaths.LOST_ITEMS_FILE, type);
    }

    // ---------------------------
    // FOUND ITEMS
    // ---------------------------

    public static void saveFoundItem(FoundItem item) {
        Type type = new TypeToken<List<FoundItem>>() {
        }.getType();
        List<FoundItem> list = readList(DataPaths.FOUND_ITEMS_FILE, type);
        list.add(item);
        writeList(DataPaths.FOUND_ITEMS_FILE, list);
    }

    public static List<FoundItem> getFoundItems() {
        Type type = new TypeToken<List<FoundItem>>() {
        }.getType();
        return readList(DataPaths.FOUND_ITEMS_FILE, type);
    }

    // ---------------------------
    // MATCH HISTORY (100% FIXED)
    // ---------------------------

    public static void saveMatch(MatchHistory match) {
        Type type = new TypeToken<List<MatchHistory>>() {
        }.getType();
        List<MatchHistory> list = readList(DataPaths.MATCH_HISTORY_FILE, type);

        list.add(match); // Add new match entry
        writeList(DataPaths.MATCH_HISTORY_FILE, list);
    }

    public static List<MatchHistory> getMatches() {
        Type type = new TypeToken<List<MatchHistory>>() {
        }.getType();
        return readList(DataPaths.MATCH_HISTORY_FILE, type);
    }

    // Backward compatibility
    public static List<MatchHistory> getMatchHistory() {
        return getMatches();
    }

    // ---------------------------
    // NOTIFICATIONS
    // ---------------------------

    public static void saveNotification(String note) {
        Type type = new TypeToken<List<String>>() {
        }.getType();
        List<String> list = readList(DataPaths.NOTIFICATION_FILE, type);
        list.add(note);
        writeList(DataPaths.NOTIFICATION_FILE, list);
    }

    public static List<String> getNotifications() {
        Type type = new TypeToken<List<String>>() {
        }.getType();
        return readList(DataPaths.NOTIFICATION_FILE, type);
    }

    // ---------------------------
    // QR HISTORY
    // ---------------------------

    public static void saveQRHistory(String itemId, String path) {
        List<QRHistory> list = readList(
                DataPaths.QR_HISTORY_FILE,
                new TypeToken<List<QRHistory>>() {
                }.getType());

        list.add(new QRHistory(itemId, path, LocalDate.now().toString()));
        writeList(DataPaths.QR_HISTORY_FILE, list);
    }

    public static List<QRHistory> getQRHistory() {
        return readList(
                DataPaths.QR_HISTORY_FILE,
                new TypeToken<List<QRHistory>>() {
                }.getType());
    }

    // ---------------------------
    // IMAGE STORAGE
    // ---------------------------

    public static void saveImage(ImageFile img) {
        List<ImageFile> list = readList(
                DataPaths.IMAGE_FILE,
                new TypeToken<List<ImageFile>>() {
                }.getType());
        list.add(img);
        writeList(DataPaths.IMAGE_FILE, list);
    }

    public static List<ImageFile> getImages() {
        return readList(
                DataPaths.IMAGE_FILE,
                new TypeToken<List<ImageFile>>() {
                }.getType());
    }

    // ---------------------------
    // USERS
    // ---------------------------

    public static List<User> getUsers() {
        Type type = new TypeToken<List<User>>() {
        }.getType();
        return readList(DataPaths.USER_FILE, type);
    }

    public static void saveUsers(List<User> users) {
        writeList(DataPaths.USER_FILE, users);
    }

    public static void saveNotificationsList(List<String> list) {
        writeList(DataPaths.NOTIFICATION_FILE, list);
    }

    public static void ensureDefaultAdmin() {
        List<User> users = getUsers();

        if (users.isEmpty()) {
            User admin = new User(
                    "U-1",
                    "System Admin",
                    "admin",
                    "admin123",
                    UserRole.ADMIN,
                    "admin@example.com",
                    "0000000000");

            users.add(admin);
            saveUsers(users);
        }
    }
}
