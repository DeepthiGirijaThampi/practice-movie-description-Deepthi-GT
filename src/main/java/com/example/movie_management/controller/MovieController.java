package com.example.movie_management.controller;

import com.example.movie_management.model.Movie;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.apache.http.HttpException;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private List<Movie> movies = new ArrayList<>();
    private int nextId = 1;
    private Client client = new Client();

    @PostMapping
    public Movie addMovie(@RequestBody Movie movie) throws IOException, HttpException {
        movie.setId(nextId++);
        String prompt = " Generate a brief movie description for a movie titled  " + movie.getTitle() + " with a rating of " + movie.getRating() +"/10";
        GenerateContentResponse response = client.models.generateContent("gemini-2.0-flash-001",prompt,null);
        movie.setDescription(response.text());
        movies.add(movie);
        return movie;
    }

    @GetMapping
    public List<Movie> getMovies(){
        return movies;
    }

}
