package com.example.tvandroidapp;

import java.io.Serializable;

public class Movie implements Serializable {
    private String title;
    private String description;
    private String studio;
    private String cardImageUrl;

    public Movie() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStudio() { return studio; }
    public void setStudio(String studio) { this.studio = studio; }

    public String getCardImageUrl() { return cardImageUrl; }
    public void setCardImageUrl(String cardImageUrl) { this.cardImageUrl = cardImageUrl; }

    @Override
    public String toString() {
        return "Movie{" + "title='" + title + '\'' + '}';
    }
}
