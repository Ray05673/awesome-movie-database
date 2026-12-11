
package com.awesome.moviedatabase;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Discussion")
public class Discussion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "D_ID")
    private int id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "date")
    private LocalDateTime date;

    @Column(name = "body", columnDefinition = "MEDIUMTEXT")
    private String body;

    @ManyToOne
    @JoinColumn(name = "U_ID", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "M_ID", nullable = false)
    private Movie movie;

    @ManyToOne
    @JoinColumn(name = "ParentDiscussion_ID")
    private Discussion parentDiscussion;

    public Discussion() {
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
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

    public Discussion getParentDiscussion() {
        return parentDiscussion;
    }

    public void setParentDiscussion(Discussion parentDiscussion) {
        this.parentDiscussion = parentDiscussion;
    }
}
