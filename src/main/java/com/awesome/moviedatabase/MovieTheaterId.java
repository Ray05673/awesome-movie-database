
package com.awesome.moviedatabase;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Embeddable
public class MovieTheaterID implements Serializable {

    @Column(name = "M_ID")
    private int movieId;

    @Column(name = "T_ID")
    private int theaterId;

    @Column(name = "showTime")
    private LocalDateTime showTime;

    public MovieTheaterID() {
    }

    public MovieTheaterID(int movieId, int theaterId, LocalDateTime showTime) {
        this.movieId = movieId;
        this.theaterId = theaterId;
        this.showTime = showTime;
    }

    public int getMovieId() {
        return movieId;
    }

    public int getTheaterId() {
        return theaterId;
    }

    public LocalDateTime getShowTime() {
        return showTime;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object)
            return true;

        if (!(object instanceof MovieTheaterID))
            return false;

        MovieTheaterID that = (MovieTheaterID) object;

        return movieId == that.movieId
                && theaterId == that.theaterId
                && Objects.equals(showTime, that.showTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(movieId, theaterId, showTime);
    }
}
