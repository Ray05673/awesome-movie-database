
package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieRepository movieRepository;
    private final TmdbService tmdbService;

    public MovieController(
            MovieRepository movieRepository,
            TmdbService tmdbService) {

        this.movieRepository = movieRepository;
        this.tmdbService = tmdbService;
    }

    // Search movies already stored in MariaDB
    @GetMapping("/search")
    public List<Movie> searchMovies(@RequestParam String name) {
        return movieRepository.findByNameContainingIgnoreCase(name);
    }

    // Search all matching movies through TMDB
    @GetMapping("/tmdb/search")
    public JsonNode searchTmdb(@RequestParam String query)
            throws IOException, InterruptedException {

        JsonNode results = new com.fasterxml.jackson.databind.ObjectMapper()
                .readTree(tmdbService.searchMovies(query));

        return results.path("results");
    }

    // Import a TMDB movie or return it if already imported
    @PostMapping("/tmdb/import/{tmdbId}")
    public Movie importTmdbMovie(@PathVariable Long tmdbId)
            throws IOException, InterruptedException {

        return tmdbService.importMovie(tmdbId);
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
    public Movie updateMovie(
            @PathVariable Integer id,
            @RequestBody Movie updateMovie) {

        return movieRepository.findById(id).map(movie -> {
            movie.setName(updateMovie.getName());
            movie.setGenre(updateMovie.getGenre());
            movie.setRunTime(updateMovie.getRunTime());
            movie.setReleaseDate(updateMovie.getReleaseDate());
            movie.setDescription(updateMovie.getDescription());

            return movieRepository.save(movie);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteMovie(@PathVariable Integer id) {
        movieRepository.deleteById(id);
    }

    @PostMapping
    public Movie addMovie(@RequestBody Movie movie) {
        return movieRepository.save(movie);
    }
}
