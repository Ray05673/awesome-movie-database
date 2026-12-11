
package com.awesome.moviedatabase;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class MovieStreamingServiceID implements Serializable {

    @Column(name = "M_ID")
    private int movieId;

    @Column(name = "S_ID")
    private int streamingServiceId;

    public MovieStreamingServiceID() {
    }

    public MovieStreamingServiceID(int movieId, int streamingServiceId) {
        this.movieId = movieId;
        this.streamingServiceId = streamingServiceId;
    }

    public int getMovieId() {
        return movieId;
    }

    public int getStreamingServiceId() {
        return streamingServiceId;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object)
            return true;
        if (!(object instanceof MovieStreamingServiceID))
            return false;

        MovieStreamingServiceID that = (MovieStreamingServiceID) object;

        return movieId == that.movieId &&
                streamingServiceId == that.streamingServiceId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(movieId, streamingServiceId);
    }
}
