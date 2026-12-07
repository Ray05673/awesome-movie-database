package com.awesome.moviedatabase;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MoviePage {

    @GetMapping("/movie-details")
    public String movieDetails() {
        return "movie-details";
    }
}