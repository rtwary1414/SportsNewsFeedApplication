package com.example.sportsnewsfeed.models;

import java.io.Serializable;

public class NewsItem implements Serializable {
    private String title;
    private String description;
    private String category;
    private int imageResId;

    public NewsItem(String title, String description, String category, int imageResId) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.imageResId = imageResId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public int getImageResId() {
        return imageResId;
    }
}