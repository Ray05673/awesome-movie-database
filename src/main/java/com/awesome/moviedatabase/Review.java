
package com.awesome.moviedatabase;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "Review", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "U_ID", "M_ID" })
})
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "R_ID")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "U_ID", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "M_ID", nullable = false)
    private Movie movie;

    @Column(nullable = false)
    private Integer rating;

    @Column(name = "reviewText")
    private String reviewText;

    @Column(name = "reviewDate")
    private LocalDateTime reviewDate;

    public Review() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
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

    public LocalDateTime getReviewDate() {
        return reviewDate;
    }

    public void setReviewDate(LocalDateTime reviewDate) {
        this.reviewDate = reviewDate;
    }
}
