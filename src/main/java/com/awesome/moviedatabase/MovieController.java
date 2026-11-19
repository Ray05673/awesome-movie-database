package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @GetMapping("/search")
    public List<Movie> searchMovies(@RequestParam String name) {
        return movieRepository.findByNameContainingIgnoreCase(name);
    }
}