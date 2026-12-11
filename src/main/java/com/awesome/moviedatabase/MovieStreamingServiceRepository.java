
package com.awesome.moviedatabase;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovieStreamingServiceRepository
        extends JpaRepository<MovieStreamingService, MovieStreamingServiceID> {

    List<MovieStreamingService> findByMovie_Id(int movieId);

    List<MovieStreamingService> findByStreamingService_Id(int streamingServiceId);
}
