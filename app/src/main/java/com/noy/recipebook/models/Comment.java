package com.noy.recipebook.models;

import java.io.Serializable;

public class Comment implements Serializable {
    private String id;
    private String userName;
    private String text;
    private String date;
    private int rating; // דירוג מ-1 עד 5

    public Comment() {
    }

    public Comment(String id, String userName, String text, String date, int rating) {
        this.id = id;
        this.userName = userName;
        this.text = text;
        this.date = date;
        this.rating = rating;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
}