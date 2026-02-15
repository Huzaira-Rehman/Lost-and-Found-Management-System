package com.lostfound.models;

public class LostItem extends Item {
    private String reporterName;
    private String reporterEmail;

    public LostItem(String id, String name, String desc, String category,
            String date, String location, String imagePath,
            String reporterName, String reporterEmail) {

        super(id, name, desc, category, date, location, imagePath);

        this.reporterName = reporterName;
        this.reporterEmail = reporterEmail;
    }

    public String getReporterName() {
        return reporterName;
    }

    public String getReporterEmail() {
        return reporterEmail;
    }
}
