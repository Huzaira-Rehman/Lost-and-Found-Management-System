package com.lostfound.models;

public class MatchHistory {

    private String lostId;
    private String foundId;
    private double score;
    private String date;

    public MatchHistory(String lostId, String foundId, double score, String date) {
        this.lostId = lostId;
        this.foundId = foundId;
        this.score = score;
        this.date = date;
    }

    public String getLostId() {
        return lostId;
    }

    public String getFoundId() {
        return foundId;
    }

    public double getScore() {
        return score;
    }

    public String getDate() {
        return date;
    }
}
