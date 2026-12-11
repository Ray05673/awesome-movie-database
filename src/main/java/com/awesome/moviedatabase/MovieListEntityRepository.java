
package com.awesome.moviedatabase;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovieListEntityRepository
        extends JpaRepository<MovieListEntity, Integer> {

    List<MovieListEntity> findByUser_Id(int userId);

    List<MovieListEntity> findByVisibilityTrue();

}
