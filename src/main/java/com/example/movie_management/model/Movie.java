package com.example.movie_management.model;

public class Movie {
    private Integer id;
    private String title;
    private double rating;
    private String description;

    public Movie(Integer id, String title, double rating, String description) {
        this.id = id;
        this.title = title;
        this.rating = rating;
        this.description = description;
    }

    public Movie(){

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
