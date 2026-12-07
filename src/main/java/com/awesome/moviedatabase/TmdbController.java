
package com.awesome.moviedatabase;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/tmdb")
public class TmdbController {

    private final TmdbService tmdbService;

    public TmdbController(TmdbService tmdbService) {
        this.tmdbService = tmdbService;
    }

    @GetMapping("/popular")
    public JsonNode getPopularMovies()
            throws IOException, InterruptedException {

        return tmdbService.getPopularMovies();
    }

    @GetMapping("/search")
    public JsonNode searchMovies(@RequestParam String query)
            throws IOException, InterruptedException {

        return tmdbService.searchMovies(query);
    }
}
