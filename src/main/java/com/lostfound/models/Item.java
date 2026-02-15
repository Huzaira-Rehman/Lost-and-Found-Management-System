package com.lostfound.models;

public class Item {
    protected String id; // unique ID
    protected String name; // item name
    protected String description; // item description
    protected String category; // phone, bag, document, etc.
    protected String date; // date reported
    protected String location; // where lost/found
    protected String imagePath; // optional image

    public Item(String id, String name, String description, String category,
            String date, String location, String imagePath) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.date = date;
        this.location = location;
        this.imagePath = imagePath;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getDate() {
        return date;
    }

    public String getLocation() {
        return location;
    }

    public String getImagePath() {
        return imagePath;
    }
}
