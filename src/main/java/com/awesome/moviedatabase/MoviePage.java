package com.awesome.moviedatabase;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.access.prepost.PreAuthorize;

@Controller
public class MoviePage {

    @GetMapping("/movie-details")
    public String movieDetails() {
        return "movie-details";
    }

    @GetMapping("/tmdb-details")
    public String tmdbMovieDetails() {
        return "tmdb-details";
    }

    @GetMapping("/admin/tmdb")
    @PreAuthorize("hasRole('ADMIN')")
    public String tmdbImportPage() {
        return "admin-tmdb";
    }
}