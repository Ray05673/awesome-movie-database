
package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/theaters")
public class TheaterController {

    private final TheaterRepository theaterRepository;
    private final MovieTheaterRepository movieTheaterRepository;
    private final MovieRepository movieRepository;

    public TheaterController(
            TheaterRepository theaterRepository,
            MovieTheaterRepository movieTheaterRepository,
            MovieRepository movieRepository) {

        this.theaterRepository = theaterRepository;
        this.movieTheaterRepository = movieTheaterRepository;
        this.movieRepository = movieRepository;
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

        // Find all movies and showtimes assigned to this theater
        List<MovieTheater> showtimes = movieTheaterRepository.findByTheater_Id(id);

        // Remove the theater's movie-showtime records
        movieTheaterRepository.deleteAll(showtimes);

        // Delete the theater
        theaterRepository.deleteById(id);
    }

    // Get all movies and showtimes at a theater
    @GetMapping("/{id}/movies")
    public List<MovieTheater> getTheaterMovies(@PathVariable int id) {
        return movieTheaterRepository.findByTheater_Id(id);
    }

    // Get all movies for the dropdown
    @GetMapping("/movies")
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    // Assign a movie and showtime to a theater
    @PostMapping("/assign")
    public MovieTheater assignMovie(
            @RequestParam int movieId,
            @RequestParam int theaterId,
            @RequestParam String showTime) {

        Movie movie = movieRepository.findById(movieId).orElse(null);
        Theater theater = theaterRepository.findById(theaterId).orElse(null);

        if (movie == null || theater == null) {
            throw new RuntimeException("Movie or theater was not found.");
        }

        LocalDateTime dateTime = LocalDateTime.parse(showTime);

        MovieTheaterID id = new MovieTheaterID(
                movieId,
                theaterId,
                dateTime);

        if (movieTheaterRepository.existsById(id)) {
            throw new RuntimeException("This movie already has this showtime at this theater.");
        }

        MovieTheater connection = new MovieTheater(
                movie,
                theater,
                dateTime);

        return movieTheaterRepository.save(connection);
    }
}
