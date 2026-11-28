package com.awesome.moviedatabase;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Discussion", schema = "AwesomeMovieDatabase")
public class Discussion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "D_ID")
    private Integer id;

    @Column(name = "title")
    private String title;

    @Column(name = "date", nullable = false)
    private LocalDateTime date;

    @Column(name = "body", nullable = false, columnDefinition = "MEDIUMTEXT")
    private String body;

    @Column(name = "U_ID", nullable = false)
    private Integer userId;

    @Column(name = "M_ID", nullable = false)
    private Integer movieId;

    @Column(name = "ParentDiscussion_ID")
    private Integer parentDiscussionId;

    public Discussion() {
    }

    // Getters and setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getMovieId() {
        return movieId;
    }

    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }

    public Integer getParentDiscussionId() {
        return parentDiscussionId;
    }

    public void setParentDiscussionId(Integer parentDiscussionId) {
        this.parentDiscussionId = parentDiscussionId;
    }
}