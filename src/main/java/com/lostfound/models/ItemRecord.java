package com.lostfound.models;

public class ItemRecord {
    private String itemId;
    private String name;
    private String status;

    public ItemRecord(String itemId, String name, String status) {
        this.itemId = itemId;
        this.name = name;
        this.status = status;
    }

    public String getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }
}
