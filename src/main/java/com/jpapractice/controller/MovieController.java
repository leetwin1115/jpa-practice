package com.jpapractice.controller;

import com.jpapractice.dto.MovieRequest;
import com.jpapractice.dto.MovieResponse;
import com.jpapractice.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @PostMapping("/movies")
    public ResponseEntity<MovieResponse> saveMovie(
            @RequestBody MovieRequest request
    ) {
        return ResponseEntity.ok(movieService.save(request));
    }

    @GetMapping("/movies")
    public ResponseEntity<List<MovieResponse>> getAllMovies() {
        return ResponseEntity.ok(movieService.findAll());
    }

    @GetMapping("/movies/{movieId}")
    public ResponseEntity<MovieResponse> getMovies(
            @PathVariable Long movieId
    ) {
        return ResponseEntity.ok(movieService.findByMovieId(movieId));
    }

    @PutMapping("/movies/{movieId}")
    public ResponseEntity<MovieResponse> updateMovie(
            @PathVariable Long movieId,
            @RequestBody MovieRequest movieRequest
    ) {
        MovieResponse updatedMovies = movieService.updateMovie(movieId, movieRequest);
        return ResponseEntity.ok(updatedMovies);
    }
}
