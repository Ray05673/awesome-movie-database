
package com.awesome.moviedatabase;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "MovieTheater")
public class MovieTheater {

    @EmbeddedId
    private MovieTheaterID id;

    @ManyToOne
    @MapsId("movieId")
    @JoinColumn(name = "M_ID")
    private Movie movie;

    @ManyToOne
    @MapsId("theaterId")
    @JoinColumn(name = "T_ID")
    private Theater theater;

    public MovieTheater() {
    }

    public MovieTheater(Movie movie, Theater theater, LocalDateTime showTime) {
        this.movie = movie;
        this.theater = theater;
        this.id = new MovieTheaterID(
                movie.getId(),
                theater.getId(),
                showTime);
    }

    public MovieTheaterID getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public Theater getTheater() {
        return theater;
    }

    public LocalDateTime getShowTime() {
        return id.getShowTime();
    }
}
