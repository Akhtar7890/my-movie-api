package com.example.movie_api.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Movie {
    private int id;

    @NotBlank(message = "Title is required")
    private String title;

    @Size(min = 10, message = "Description should be at least 10 characters")
    private String description;

    // Constructors
    public Movie() {}
    public Movie(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}