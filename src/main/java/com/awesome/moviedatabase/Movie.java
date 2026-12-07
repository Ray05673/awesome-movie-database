
package com.awesome.moviedatabase;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "Movie")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "M_ID")
    private int id;

    @Column(name = "M_Name", nullable = false, length = 100)
    private String name;

    @Column(name = "genre", nullable = false, length = 100)
    private String genre;

    @Column(name = "runTime", nullable = false)
    private int runTime;

    @Column(name = "releaseDate", nullable = false)
    private LocalDate releaseDate;

    @Column(name = "M_Description", columnDefinition = "MEDIUMTEXT")
    private String description;

    @Column(name = "tmdb_id", unique = true)
    private Long tmdbId;

    @Column(name = "poster_path")
    private String posterPath;

    public Movie() {
    }

    public Movie(String name, String genre, int runTime,
            LocalDate releaseDate, String description) {
        this.name = name;
        this.genre = genre;
        this.runTime = runTime;
        this.releaseDate = releaseDate;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getRunTime() {
        return runTime;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setRunTime(int runTime) {
        this.runTime = runTime;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getTmdbId() {
        return tmdbId;
    }

    public void setTmdbId(Long tmdbId) {
        this.tmdbId = tmdbId;
    }

    public String getPosterPath() {
        return posterPath;
    }

    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }
}
