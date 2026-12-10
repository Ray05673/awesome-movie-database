
package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;

@RestController
@RequestMapping("/api/tmdb")
public class TmdbController {

    private final TmdbService tmdbService;

    public TmdbController(TmdbService tmdbService) {
        this.tmdbService = tmdbService;
    }

    @GetMapping(value = "/popular", produces = MediaType.APPLICATION_JSON_VALUE)
    public String getPopularMovies()
            throws IOException, InterruptedException {

        return tmdbService.getPopularMovies();
    }

    @GetMapping(value = "/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public String searchMovies(@RequestParam String query)
            throws IOException, InterruptedException {

        return tmdbService.searchMovies(query);
    }

    @PostMapping("/import/{tmdbId}")
    public Movie importMovie(@PathVariable Long tmdbId)
            throws IOException, InterruptedException {

        return tmdbService.importMovie(tmdbId);
    }

    @PostMapping("/update-poster/{movieId}")
    public Movie updateMoviePoster(
            @PathVariable Integer movieId,
            @RequestBody Long tmdbId)
            throws IOException, InterruptedException {

        return tmdbService.updateMoviePoster(movieId, tmdbId);
    }

    @GetMapping("/movie/{tmdbId}")
    public String getMovieDetails(@PathVariable Long tmdbId)
            throws IOException, InterruptedException {
        return tmdbService.getMovieDetailsJson(tmdbId);
    }

    @GetMapping("/movie/{tmdbId}/director")
    public String getMovieDirector(@PathVariable Long tmdbId)
            throws IOException, InterruptedException {

        JsonNode credits = tmdbService.getMovieCredits(tmdbId);

        for (JsonNode person : credits.path("crew")) {
            if (person.path("job").asText().equals("Director")) {
                return person.path("name").asText();
            }
        }

        return "Director not available";
    }

    @GetMapping("/movie/{tmdbId}/cast")
    public JsonNode getMovieCast(@PathVariable Long tmdbId)
            throws IOException, InterruptedException {

        JsonNode credits = tmdbService.getMovieCredits(tmdbId);
        JsonNode cast = credits.path("cast");

        return cast;
    }
}
