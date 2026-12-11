
package com.awesome.moviedatabase;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovieTheaterRepository extends JpaRepository<MovieTheater, MovieTheaterID> {

    List<MovieTheater> findByTheater_Id(int theaterId);

    List<MovieTheater> findByMovie_Id(int movieId);

}
