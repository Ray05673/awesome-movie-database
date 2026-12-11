
package com.awesome.moviedatabase;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TheaterRepository extends JpaRepository<Theater, Integer> {

    List<Theater> findByNameContainingIgnoreCase(String name);

}
