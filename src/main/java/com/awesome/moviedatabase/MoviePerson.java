
package com.awesome.moviedatabase;

import jakarta.persistence.*;

@Entity
@Table(name = "MoviePerson")
public class MoviePerson {

    @EmbeddedId
    private MoviePersonID id;

    @ManyToOne
    @MapsId("movieId")
    @JoinColumn(name = "M_ID")
    private Movie movie;

    @ManyToOne
    @MapsId("personId")
    @JoinColumn(name = "P_ID")
    private Person person;

    @Column(name = "role", length = 100)
    private String role;

    public MoviePerson() {
    }

    public MoviePerson(Movie movie, Person person, String relation) {
        this.movie = movie;
        this.person = person;
        this.id = new MoviePersonID(
                movie.getId(),
                person.getId(),
                relation);
    }

    public MoviePersonID getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public Person getPerson() {
        return person;
    }

    public String getRelation() {
        return id.getRelation();
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
