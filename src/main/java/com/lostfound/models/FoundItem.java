package com.lostfound.models;

public class FoundItem extends Item {
    private String finderName;
    private String finderEmail;

    public FoundItem(String id, String name, String desc, String category,
            String date, String location, String imagePath,
            String finderName, String finderEmail) {

        super(id, name, desc, category, date, location, imagePath);

        this.finderName = finderName;
        this.finderEmail = finderEmail;
    }

    public String getFinderName() {
        return finderName;
    }

    public String getFinderEmail() {
        return finderEmail;
    }
}
