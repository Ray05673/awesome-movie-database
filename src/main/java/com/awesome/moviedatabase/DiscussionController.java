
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

    // Response includes the username
    public record DiscussionResponse(
            Integer id,
            String title,
            LocalDateTime date,
            String body,
            Integer userId,
            Integer movieId,
            Integer parentDiscussionId,
            String username) {
    }

    // Convert discussion into a response with username
    private DiscussionResponse toResponse(Discussion discussion) {

        String username = userRepository.findById(discussion.getUserId())
                .map(User::getUserName)
                .orElse("Unknown User");

        return new DiscussionResponse(
                discussion.getId(),
                discussion.getTitle(),
                discussion.getDate(),
                discussion.getBody(),
                discussion.getUserId(),
                discussion.getMovieId(),
                discussion.getParentDiscussionId(),
                username);
    }

    // Get all main discussions for a movie
    @GetMapping("/movie/{movieId}")
    public List<DiscussionResponse> getMovieDiscussions(
            @PathVariable Integer movieId) {

        return discussionRepository
                .findByMovieIdAndParentDiscussionIdIsNull(movieId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Get replies to a discussion
    @GetMapping("/{discussionId}/replies")
    public List<DiscussionResponse> getReplies(
            @PathVariable Integer discussionId) {

        return discussionRepository
                .findByParentDiscussionId(discussionId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Create a new discussion
    @PostMapping
    public DiscussionResponse createDiscussion(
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

        Discussion saved = discussionRepository.save(newDiscussion);

        return toResponse(saved);
    }

    // Reply to an existing discussion
    @PostMapping("/{discussionId}/replies")
    public DiscussionResponse createReply(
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

        Discussion saved = discussionRepository.save(newReply);

        return toResponse(saved);
    }
}
