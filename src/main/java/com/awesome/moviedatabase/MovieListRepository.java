
package com.awesome.moviedatabase;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovieListRepository
        extends JpaRepository<MovieList, MovieListID> {

    List<MovieList> findByMovieList_Id(int listId);

    boolean existsById(MovieListID id);
}
