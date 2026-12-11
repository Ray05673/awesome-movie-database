
package com.awesome.moviedatabase;

import jakarta.persistence.*;

@Entity
@Table(name = "MovieList")
public class MovieList {

    @EmbeddedId
    private MovieListID id;

    @ManyToOne
    @MapsId("movieId")
    @JoinColumn(name = "M_ID")
    private Movie movie;

    @ManyToOne
    @MapsId("listId")
    @JoinColumn(name = "L_ID")
    private MovieListEntity movieList;

    public MovieList() {
    }

    public MovieList(Movie movie, MovieListEntity movieList) {
        this.movie = movie;
        this.movieList = movieList;

        this.id = new MovieListID(
                movie.getId(),
                movieList.getId());
    }

    public MovieListID getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public MovieListEntity getMovieList() {
        return movieList;
    }
}
