package com.lostfound.qr;

public class QRHistory {
    private String itemId;
    private String filePath;
    private String date;

    public QRHistory(String itemId, String filePath, String date) {
        this.itemId = itemId;
        this.filePath = filePath;
        this.date = date;
    }

    public String getItemId() {
        return itemId;
    }

    public String getFilePath() {
        return filePath;
    }

    public String getDate() {
        return date;
    }
}
