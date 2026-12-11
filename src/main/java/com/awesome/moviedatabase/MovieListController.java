
package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import java.util.List;

@RestController
@RequestMapping("/api/lists")
public class MovieListController {

    private final MovieListEntityRepository listRepository;
    private final MovieListRepository movieListRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public MovieListController(
            MovieListEntityRepository listRepository,
            MovieListRepository movieListRepository,
            UserRepository userRepository,
            MovieRepository movieRepository) {
        this.listRepository = listRepository;
        this.movieListRepository = movieListRepository;
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }

    // Get the currently logged-in user
    private User getLoggedInUser(Authentication authentication) {
        return userRepository.findByUserName(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found."));
    }

    // Get all lists belonging to the logged-in user
    @GetMapping
    public List<MovieListEntity> getUserLists(Authentication authentication) {

        User user = getLoggedInUser(authentication);

        return listRepository.findByUser_Id(user.getId());
    }

    // Get all publicly visible lists
    @GetMapping("/public")
    public List<MovieListEntity> getPublicLists() {

        return listRepository.findAll()
                .stream()
                .filter(MovieListEntity::isVisibility)
                .toList();
    }

    // View movies in a public list
    @GetMapping("/public/{listId}/movies")
    public List<MovieList> getMoviesInPublicList(
            @PathVariable int listId) {

        MovieListEntity movieList = listRepository.findById(listId)
                .orElseThrow(() -> new RuntimeException("List not found."));

        if (!movieList.isVisibility()) {
            throw new RuntimeException("This list is private.");
        }

        return movieListRepository.findByMovieList_Id(listId);
    }

    // Create a new personalized list
    @PostMapping
    public MovieListEntity createList(
            @RequestBody MovieListEntity newList,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        newList.setUser(user);

        return listRepository.save(newList);
    }

    // Update a list
    @PutMapping("/{id}")
    public MovieListEntity updateList(
            @PathVariable int id,
            @RequestBody MovieListEntity updatedList,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        MovieListEntity list = listRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("List not found."));

        if (!list.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You cannot edit this list.");
        }

        list.setName(updatedList.getName());
        list.setDescription(updatedList.getDescription());
        list.setVisibility(updatedList.isVisibility());

        return listRepository.save(list);
    }

    // Delete a list
    @DeleteMapping("/{id}")
    public void deleteList(
            @PathVariable int id,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        MovieListEntity list = listRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("List not found."));

        if (!list.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You cannot delete this list.");
        }

        List<MovieList> movies = movieListRepository.findByMovieList_Id(id);

        movieListRepository.deleteAll(movies);

        listRepository.delete(list);
    }

    // Add a movie to a personalized list
    @PostMapping("/{listId}/movies/{movieId}")
    public MovieList addMovieToList(
            @PathVariable int listId,
            @PathVariable int movieId,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        MovieListEntity movieList = listRepository.findById(listId)
                .orElseThrow(() -> new RuntimeException("List not found."));

        if (!movieList.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You cannot modify this list.");
        }

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found."));

        MovieListID movieListID = new MovieListID(movieId, listId);

        if (movieListRepository.existsById(movieListID)) {
            throw new RuntimeException("This movie is already in the list.");
        }

        MovieList movieEntry = new MovieList(movie, movieList);

        return movieListRepository.save(movieEntry);
    }

    // View all movies in a personalized list
    @GetMapping("/{listId}/movies")
    public List<MovieList> getMoviesInList(
            @PathVariable int listId,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        MovieListEntity movieList = listRepository.findById(listId)
                .orElseThrow(() -> new RuntimeException("List not found."));

        if (!movieList.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You cannot view this list.");
        }

        return movieListRepository.findByMovieList_Id(listId);
    }

    // Remove a movie from a personalized list
    @DeleteMapping("/{listId}/movies/{movieId}")
    public void removeMovieFromList(
            @PathVariable int listId,
            @PathVariable int movieId,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        MovieListEntity movieList = listRepository.findById(listId)
                .orElseThrow(() -> new RuntimeException("List not found."));

        if (!movieList.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You cannot modify this list.");
        }

        MovieListID movieListID = new MovieListID(movieId, listId);

        if (!movieListRepository.existsById(movieListID)) {
            throw new RuntimeException("Movie is not in this list.");
        }

        movieListRepository.deleteById(movieListID);
    }

}
