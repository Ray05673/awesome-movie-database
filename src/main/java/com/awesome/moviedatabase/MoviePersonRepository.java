
package com.awesome.moviedatabase;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MoviePersonRepository
        extends JpaRepository<MoviePerson, MoviePersonID> {

    List<MoviePerson> findByMovie_Id(int movieId);

    List<MoviePerson> findByPerson_Id(int personId);
}
