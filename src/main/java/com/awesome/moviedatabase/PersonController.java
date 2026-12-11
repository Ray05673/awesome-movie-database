
package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonController {

    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @GetMapping
    public List<Person> getAllPeople() {
        return personRepository.findAll();
    }

    @GetMapping("/search")
    public List<Person> searchPeople(@RequestParam String name) {
        return personRepository.findByNameContainingIgnoreCase(name);
    }

    @GetMapping("/{id}")
    public Person getPersonById(@PathVariable int id) {
        return personRepository.findById(id).orElse(null);
    }
}
