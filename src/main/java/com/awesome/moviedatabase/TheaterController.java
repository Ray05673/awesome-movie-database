
package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/theaters")
public class TheaterController {

    private final TheaterRepository theaterRepository;
    private final MovieTheaterRepository movieTheaterRepository;

    public TheaterController(
            TheaterRepository theaterRepository,
            MovieTheaterRepository movieTheaterRepository) {

        this.theaterRepository = theaterRepository;
        this.movieTheaterRepository = movieTheaterRepository;
    }

    // Get all theaters
    @GetMapping
    public List<Theater> getAllTheaters() {
        return theaterRepository.findAll();
    }

    // Search theaters by name
    @GetMapping("/search")
    public List<Theater> searchTheaters(@RequestParam String name) {
        return theaterRepository.findByNameContainingIgnoreCase(name);
    }

    // Add a theater
    @PostMapping
    public Theater addTheater(@RequestBody Theater theater) {
        return theaterRepository.save(theater);
    }

    // Update a theater
    @PutMapping("/{id}")
    public Theater updateTheater(
            @PathVariable int id,
            @RequestBody Theater updatedTheater) {

        Theater theater = theaterRepository.findById(id).orElse(null);

        if (theater == null) {
            return null;
        }

        theater.setName(updatedTheater.getName());
        theater.setLocation(updatedTheater.getLocation());
        theater.setDescription(updatedTheater.getDescription());

        return theaterRepository.save(theater);
    }

    // Delete a theater
    @DeleteMapping("/{id}")
    public void deleteTheater(@PathVariable int id) {
        theaterRepository.deleteById(id);
    }

    // Get all movies and showtimes at a theater
    @GetMapping("/{id}/movies")
    public List<MovieTheater> getTheaterMovies(@PathVariable int id) {
        return movieTheaterRepository.findByTheater_Id(id);
    }
}
