
package com.awesome.moviedatabase;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class MoviePersonID implements Serializable {

    @Column(name = "M_ID")
    private int movieId;

    @Column(name = "P_ID")
    private int personId;

    @Column(name = "relation")
    private String relation;

    public MoviePersonID() {
    }

    public MoviePersonID(int movieId, int personId, String relation) {
        this.movieId = movieId;
        this.personId = personId;
        this.relation = relation;
    }

    public int getMovieId() {
        return movieId;
    }

    public int getPersonId() {
        return personId;
    }

    public String getRelation() {
        return relation;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object)
            return true;

        if (!(object instanceof MoviePersonID))
            return false;

        MoviePersonID that = (MoviePersonID) object;

        return movieId == that.movieId
                && personId == that.personId
                && Objects.equals(relation, that.relation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(movieId, personId, relation);
    }
}
