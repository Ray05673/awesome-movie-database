
package com.awesome.moviedatabase;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StreamingServiceRepository
        extends JpaRepository<StreamingService, Integer> {

    List<StreamingService> findByNameContainingIgnoreCase(String name);
}
