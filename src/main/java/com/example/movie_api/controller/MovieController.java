package com.example.movie_api.controller;

import com.example.movie_api.model.Movie;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;


//Handles incoming HTTP requests for Movie management.
@RestController
@RequestMapping("/api/movies")
public class MovieController {

    // In-memory data store
    private final List<Movie> movieStore = new ArrayList<>();
    private int nextId = 1;

    // Add a new movie (POST)
    @PostMapping
    public ResponseEntity<Movie> addMovie(@Valid @RequestBody Movie movie) {
        movie.setId(nextId++);
        movieStore.add(movie);
        // Prints state of movieStore after adding a movie to check on console
        System.out.println("Added movie: " + movie.getTitle());
        return ResponseEntity.status(201).body(movie);
    }

    // Get a single movie by ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable int id) {
        return movieStore.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }
}
