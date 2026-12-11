
package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonController {

    private final PersonRepository personRepository;
    private final MoviePersonRepository moviePersonRepository;

    public PersonController(PersonRepository personRepository, MoviePersonRepository moviePersonRepository) {
        this.personRepository = personRepository;
        this.moviePersonRepository = moviePersonRepository;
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

    // Manually add a person
    @PostMapping
    public Person addPerson(@RequestBody Person person) {
        return personRepository.save(person);
    }

    // Get all movies associated with a person
    @GetMapping("/{id}/movies")
    public List<MoviePerson> getPersonMovies(@PathVariable int id) {
        return moviePersonRepository.findByPerson_Id(id);
    }
}
