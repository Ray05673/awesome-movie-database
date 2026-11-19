package com.awesome.moviedatabase;

import org.springframework.data.jpg.reposirtory.JpaRepository;
import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    List<Movie> findByNameContainingIgnoreCase(String name);

}
