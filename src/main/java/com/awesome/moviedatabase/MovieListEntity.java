
package com.awesome.moviedatabase;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "List")
public class MovieListEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "L_ID")
    private int id;

    @Column(name = "L_NAME", nullable = false, length = 100)
    private String name;

    @Column(name = "createdOn", insertable = false, updatable = false)
    private LocalDateTime createdOn;

    @Column(name = "visibility", nullable = false)
    private boolean visibility;

    @Column(name = "L_Description", columnDefinition = "MEDIUMTEXT")
    private String description;

    @ManyToOne
    @JoinColumn(name = "U_ID", nullable = false)
    private User user;

    public MovieListEntity() {
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public boolean isVisibility() {
        return visibility;
    }

    public void setVisibility(boolean visibility) {
        this.visibility = visibility;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
