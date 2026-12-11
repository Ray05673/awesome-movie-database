
package com.awesome.moviedatabase;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/streaming-services")
public class StreamingServiceController {

    private final StreamingServiceRepository streamingServiceRepository;
    private final MovieStreamingServiceRepository movieStreamingServiceRepository;
    private final MovieRepository movieRepository;

    public StreamingServiceController(
            StreamingServiceRepository streamingServiceRepository,
            MovieStreamingServiceRepository movieStreamingServiceRepository,
            MovieRepository movieRepository) {

        this.streamingServiceRepository = streamingServiceRepository;
        this.movieStreamingServiceRepository = movieStreamingServiceRepository;
        this.movieRepository = movieRepository;
    }

    @GetMapping
    public List<StreamingService> getAllServices() {
        return streamingServiceRepository.findAll();
    }

    @GetMapping("/search")
    public List<StreamingService> searchServices(@RequestParam String name) {
        return streamingServiceRepository.findByNameContainingIgnoreCase(name);
    }

    @PostMapping
    public StreamingService addService(@RequestBody StreamingService service) {
        return streamingServiceRepository.save(service);
    }

    @PutMapping("/{id}")
    public StreamingService updateService(
            @PathVariable int id,
            @RequestBody StreamingService updatedService) {

        StreamingService service = streamingServiceRepository.findById(id).orElse(null);

        if (service == null) {
            return null;
        }

        service.setName(updatedService.getName());
        service.setCompanyOwner(updatedService.getCompanyOwner());
        service.setDescription(updatedService.getDescription());

        return streamingServiceRepository.save(service);
    }

    @DeleteMapping("/{id}")
    public void deleteService(@PathVariable int id) {
        streamingServiceRepository.deleteById(id);
    }

    @GetMapping("/movies")
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @GetMapping("/{id}/movies")
    public List<MovieStreamingService> getServiceMovies(@PathVariable int id) {
        return movieStreamingServiceRepository.findByStreamingService_Id(id);
    }

    @PostMapping("/assign")
    public MovieStreamingService assignMovie(
            @RequestParam int movieId,
            @RequestParam int serviceId) {

        Movie movie = movieRepository.findById(movieId).orElse(null);

        StreamingService service = streamingServiceRepository.findById(serviceId).orElse(null);

        if (movie == null || service == null) {
            throw new RuntimeException("Movie or streaming service was not found.");
        }

        MovieStreamingServiceID id = new MovieStreamingServiceID(movieId, serviceId);

        if (movieStreamingServiceRepository.existsById(id)) {
            throw new RuntimeException("This movie is already assigned to this service.");
        }

        MovieStreamingService connection = new MovieStreamingService(movie, service);

        return movieStreamingServiceRepository.save(connection);
    }
}
