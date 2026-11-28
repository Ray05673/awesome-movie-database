package com.awesome.moviedatabase;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminControl {

    private final MovieRepository movieRepository;

    public AdminControl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        long totalMovies = movieRepository.count();

        model.addAttribute("totalMovies", totalMovies);

        return "admin-dashboard";
    }
}