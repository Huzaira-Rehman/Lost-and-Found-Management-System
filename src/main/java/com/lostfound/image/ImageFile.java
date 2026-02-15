package com.lostfound.image;

public class ImageFile {
    private String itemId;
    private String path;
    private String uploadedDate;

    public ImageFile(String itemId, String path, String uploadedDate) {
        this.itemId = itemId;
        this.path = path;
        this.uploadedDate = uploadedDate;
    }

    public String getItemId() {
        return itemId;
    }

    public String getPath() {
        return path;
    }

    public String getUploadedDate() {
        return uploadedDate;
    }
}
