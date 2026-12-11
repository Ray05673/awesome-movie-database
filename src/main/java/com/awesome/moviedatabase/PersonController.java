
package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonController {

    private final PersonRepository personRepository;
    private final MoviePersonRepository moviePersonRepository;
    private final MovieRepository movieRepository;

    public PersonController(
            PersonRepository personRepository,
            MoviePersonRepository moviePersonRepository,
            MovieRepository movieRepository) {

        this.personRepository = personRepository;
        this.moviePersonRepository = moviePersonRepository;
        this.movieRepository = movieRepository;
    }

    // Get all people
    @GetMapping
    public List<Person> getAllPeople() {
        return personRepository.findAll();
    }

    // Search people by name
    @GetMapping("/search")
    public List<Person> searchPeople(@RequestParam String name) {
        return personRepository.findByNameContainingIgnoreCase(name);
    }

    // Get one person by ID
    @GetMapping("/{id}")
    public Person getPersonById(@PathVariable int id) {
        return personRepository.findById(id).orElse(null);
    }

    // Add a person
    @PostMapping
    public Person addPerson(@RequestBody Person person) {
        return personRepository.save(person);
    }

    // Get all movies for the dropdown
    @GetMapping("/movies")
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    // Get all movies associated with a person
    @GetMapping("/{id}/movies")
    public List<MoviePerson> getPersonMovies(@PathVariable int id) {
        return moviePersonRepository.findByPerson_Id(id);
    }

    // Add a movie credit
    @PostMapping("/credits")
    public MoviePerson addMovieCredit(@RequestBody MovieCreditRequest request) {

        Movie movie = movieRepository.findById(request.getMovieId()).orElse(null);
        Person person = personRepository.findById(request.getPersonId()).orElse(null);

        if (movie == null || person == null) {
            throw new RuntimeException("Movie or person was not found.");
        }

        MoviePerson credit = new MoviePerson(
                movie,
                person,
                request.getRelation());

        return moviePersonRepository.save(credit);
    }
}
