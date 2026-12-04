
package com.awesome.moviedatabase;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RRSP extends JpaRepository<Review, Integer> {

    List<Review> findByMovieId(Integer movieId);

    List<Review> findByUserId(Integer userId);

    Optional<Review> findByUserIdAndMovieId(Integer userId, Integer movieId);
}
