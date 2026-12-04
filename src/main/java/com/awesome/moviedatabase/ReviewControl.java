
package com.awesome.moviedatabase;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
public class ReviewControl {

    private final RRSP reviewRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public ReviewControl(
            RRSP reviewRepository,
            UserRepository userRepository,
            MovieRepository movieRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }

    @GetMapping("/movie/{movieId}")
    public List<Review> getMovieReviews(@PathVariable Integer movieId) {
        return reviewRepository.findByMovieId(movieId);
    }

    @PostMapping
    public ResponseEntity<?> submitReview(
            @RequestBody ReviewRequest request,
            Authentication authentication) {

        if (authentication == null) {
            return ResponseEntity.status(401).body("Please log in first.");
        }

        if (request.getRating() == null ||
                request.getRating() < 1 ||
                request.getRating() > 5) {
            return ResponseEntity.badRequest().body("Rating must be between 1 and 5.");
        }

        User user = userRepository.findByUserName(authentication.getName())
                .orElse(null);

        Movie movie = movieRepository.findById(request.getMovieId())
                .orElse(null);

        if (user == null || movie == null) {
            return ResponseEntity.badRequest().body("User or movie not found.");
        }

        Review review = reviewRepository
                .findByUserIdAndMovieId(user.getId(), movie.getId())
                .orElse(new Review());

        review.setUser(user);
        review.setMovie(movie);
        review.setRating(request.getRating());
        review.setReviewText(request.getReviewText());
        review.setReviewDate(LocalDateTime.now());

        return ResponseEntity.ok(reviewRepository.save(review));
    }

    public static class ReviewRequest {
        private Integer movieId;
        private Integer rating;
        private String reviewText;

        public Integer getMovieId() {
            return movieId;
        }

        public void setMovieId(Integer movieId) {
            this.movieId = movieId;
        }

        public Integer getRating() {
            return rating;
        }

        public void setRating(Integer rating) {
            this.rating = rating;
        }

        public String getReviewText() {
            return reviewText;
        }

        public void setReviewText(String reviewText) {
            this.reviewText = reviewText;
        }
    }
}
