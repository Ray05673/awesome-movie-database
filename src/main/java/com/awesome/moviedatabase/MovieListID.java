
package com.awesome.moviedatabase;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class MovieListID implements Serializable {

    @Column(name = "M_ID")
    private int movieId;

    @Column(name = "L_ID")
    private int listId;

    public MovieListID() {
    }

    public MovieListID(int movieId, int listId) {
        this.movieId = movieId;
        this.listId = listId;
    }

    public int getMovieId() {
        return movieId;
    }

    public int getListId() {
        return listId;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object)
            return true;

        if (!(object instanceof MovieListID))
            return false;

        MovieListID that = (MovieListID) object;

        return movieId == that.movieId && listId == that.listId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(movieId, listId);
    }
}
