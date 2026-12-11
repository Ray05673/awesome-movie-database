
package com.awesome.moviedatabase;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    List<Movie> findByNameContainingIgnoreCase(String name);

    boolean existsByTmdbId(Long tmdbId);

    Optional<Movie> findByTmdbId(Long tmdbId);
}
