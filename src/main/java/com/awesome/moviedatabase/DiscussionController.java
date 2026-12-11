
package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/discussions")
public class DiscussionController {

    private final DiscussionRepository discussionRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public DiscussionController(
            DiscussionRepository discussionRepository,
            UserRepository userRepository,
            MovieRepository movieRepository) {

        this.discussionRepository = discussionRepository;
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }

    // Get all main discussions for a movie
    @GetMapping("/movie/{movieId}")
    public List<Discussion> getMovieDiscussions(
            @PathVariable Integer movieId) {

        return discussionRepository
                .findByMovieIdAndParentDiscussionIdIsNull(movieId);
    }

    // Get replies to a discussion
    @GetMapping("/{discussionId}/replies")
    public List<Discussion> getReplies(
            @PathVariable Integer discussionId) {

        return discussionRepository
                .findByParentDiscussionId(discussionId);
    }

    // Create a new discussion
    @PostMapping
    public Discussion createDiscussion(
            @RequestParam Integer movieId,
            @RequestBody Discussion newDiscussion,
            Authentication authentication) {

        if (newDiscussion.getTitle() == null ||
                newDiscussion.getTitle().isBlank() ||
                newDiscussion.getBody() == null ||
                newDiscussion.getBody().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Discussion title and message are required.");
        }

        User user = userRepository
                .findByUserName(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found."));

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Movie not found."));

        newDiscussion.setId(null);
        newDiscussion.setUserId(user.getId());
        newDiscussion.setMovieId(movie.getId());
        newDiscussion.setParentDiscussionId(null);
        newDiscussion.setDate(LocalDateTime.now());

        return discussionRepository.save(newDiscussion);
    }

    // Reply to an existing discussion
    @PostMapping("/{discussionId}/replies")
    public Discussion createReply(
            @PathVariable Integer discussionId,
            @RequestBody Discussion newReply,
            Authentication authentication) {

        if (newReply.getBody() == null ||
                newReply.getBody().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Reply message is required.");
        }

        User user = userRepository
                .findByUserName(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found."));

        Discussion parent = discussionRepository.findById(discussionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Discussion not found."));

        newReply.setId(null);
        newReply.setTitle("Reply");
        newReply.setUserId(user.getId());
        newReply.setMovieId(parent.getMovieId());
        newReply.setParentDiscussionId(parent.getId());
        newReply.setDate(LocalDateTime.now());

        return discussionRepository.save(newReply);
    }
}
