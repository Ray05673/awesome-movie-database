package com.awesome.moviedatabase;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminControl {

    private final MovieRepository movieRepository;
    private final UserRepository userRepository;
    private final DiscussionRepository discussionRepository;

    public AdminControl(MovieRepository movieRepository, UserRepository userRepository,
            DiscussionRepository discussionRepository) {
        this.movieRepository = movieRepository;
        this.userRepository = userRepository;
        this.discussionRepository = discussionRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        long totalMovies = movieRepository.count();
        long totalUsers = userRepository.count();
        long totalDiscussions = discussionRepository.count();

        model.addAttribute("totalMovies", totalMovies);
        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalDiscussions", totalDiscussions);

        return "admin-dashboard";
    }

    @GetMapping("/movies")
    public String manageMovies() {
        return "admin-movies";
    }

    @GetMapping("/users")
    public String manageUsers() {
        return "admin-users";
    }

    @GetMapping("/people")
    public String managePeople() {
        return "admin-people";
    }
}