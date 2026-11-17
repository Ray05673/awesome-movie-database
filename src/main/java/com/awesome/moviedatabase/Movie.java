package com.awesome.moviedatabase;

public class Movie {

    private int id;
    private String name;
    private String genre;
    private int runTime;
    private String releaseDate;
    private String description;

    public Movie(int id, String name, String genre, int runTime,
            String releaseDate, String description) {
        this.id = id;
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

    public String getReleaseDate() {
        return releaseDate;
    }

    public String getDescription() {
        return description;
    }
}
