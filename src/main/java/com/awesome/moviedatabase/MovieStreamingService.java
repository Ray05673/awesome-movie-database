
package com.awesome.moviedatabase;

import jakarta.persistence.*;

@Entity
@Table(name = "MovieStreamingService")
public class MovieStreamingService {

    @EmbeddedId
    private MovieStreamingServiceID id;

    @ManyToOne
    @MapsId("movieId")
    @JoinColumn(name = "M_ID")
    private Movie movie;

    @ManyToOne
    @MapsId("streamingServiceId")
    @JoinColumn(name = "S_ID")
    private StreamingService streamingService;

    public MovieStreamingService() {
    }

    public MovieStreamingService(Movie movie, StreamingService streamingService) {
        this.movie = movie;
        this.streamingService = streamingService;

        this.id = new MovieStreamingServiceID(
                movie.getId(),
                streamingService.getId());
    }

    public MovieStreamingServiceID getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public StreamingService getStreamingService() {
        return streamingService;
    }
}
