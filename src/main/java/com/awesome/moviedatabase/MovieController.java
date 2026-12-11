package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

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

    @GetMapping
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable int id) {
        return movieRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Movie updateMovie(@PathVariable Integer id, @RequestBody Movie updateMovie) {
        // TODO: process PUT request

        return movieRepository.findById(id).map(movie -> {
            movie.setName(updateMovie.getName());
            movie.setGenre(updateMovie.getGenre());
            movie.setRunTime(updateMovie.getRunTime());
            movie.setReleaseDate(updateMovie.getReleaseDate());
            movie.setDescription(updateMovie.getDescription());
            return movieRepository.save(movie);
        })
                .orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteMovie(@PathVariable Integer id) {
        movieRepository.deleteById(id);
    }

    @PostMapping
    public Movie addMovie(@RequestBody Movie movie) {
        // TODO: process POST request

        return movieRepository.save(movie);
    }

    @GetMapping("tmdb/search")
    public JsonNode searchTmdbMovies(@RequestParam String query) {
        return tmdbService.searchMoviesJson(query).path("results");
    }

}
