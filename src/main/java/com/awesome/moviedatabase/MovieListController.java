
package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/lists")
public class MovieListController {

    private final MovieListEntityRepository listRepository;
    private final MovieListRepository movieListRepository;
    private final UserRepository userRepository;

    public MovieListController(
            MovieListEntityRepository listRepository,
            MovieListRepository movieListRepository,
            UserRepository userRepository) {

        this.listRepository = listRepository;
        this.movieListRepository = movieListRepository;
        this.userRepository = userRepository;
    }

    // Get all lists belonging to a user
    @GetMapping("/user/{userId}")
    public List<MovieListEntity> getUserLists(@PathVariable int userId) {
        return listRepository.findByUser_Id(userId);
    }

    // Create a new personalized list
    @PostMapping
    public MovieListEntity createList(
            @RequestParam int userId,
            @RequestBody MovieListEntity newList) {

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            throw new RuntimeException("User was not found.");
        }

        newList.setUser(user);

        return listRepository.save(newList);
    }

    // Update a list
    @PutMapping("/{id}")
    public MovieListEntity updateList(
            @PathVariable int id,
            @RequestBody MovieListEntity updatedList) {

        MovieListEntity list = listRepository.findById(id).orElse(null);

        if (list == null) {
            return null;
        }

        list.setName(updatedList.getName());
        list.setDescription(updatedList.getDescription());
        list.setVisibility(updatedList.isVisibility());

        return listRepository.save(list);
    }

    // Delete a list
    @DeleteMapping("/{id}")
    public void deleteList(@PathVariable int id) {

        List<MovieList> movies = movieListRepository.findByMovieList_Id(id);

        movieListRepository.deleteAll(movies);

        listRepository.deleteById(id);
    }
}
