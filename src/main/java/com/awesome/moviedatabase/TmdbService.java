
package com.awesome.moviedatabase;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class TmdbService {

        @Value("${tmdb.api.base-url}")
        private String baseUrl;

        @Value("${tmdb.api.key}")
        private String apiKey;

        private final HttpClient client = HttpClient.newHttpClient();
        private final ObjectMapper objectMapper = new ObjectMapper();
        private final MovieRepository movieRepository;

        public TmdbService(MovieRepository movieRepository) {
                this.movieRepository = movieRepository;
        }

        public String getPopularMovies()
                        throws IOException, InterruptedException {
                return sendRequest("/movie/popular?language=en-US&page=1");
        }

        public String searchMovies(String query)
                        throws IOException, InterruptedException {

                String encodedQuery = URLEncoder.encode(
                                query, StandardCharsets.UTF_8);

                return sendRequest(
                                "/search/movie?query=" + encodedQuery
                                                + "&include_adult=false&language=en-US&page=1");
        }

        public JsonNode getMovieDetails(Long tmdbId)
                        throws IOException, InterruptedException {

                return objectMapper.readTree(
                                sendRequest("/movie/" + tmdbId + "?language=en-US"));
        }

        public String getMovieDetailsJson(Long tmdbId)
                        throws IOException, InterruptedException {
                return sendRequest("/movie/" + tmdbId + "?language=en-US");
        }

        // Import a movie or refresh its poster if it already exists.
        public Movie importMovie(Long tmdbId)
                        throws IOException, InterruptedException {

                Movie movie = movieRepository.findByTmdbId(tmdbId).orElse(null);

                if (movie != null) {
                        String poster = findPosterPath(tmdbId);

                        if (poster != null) {
                                movie.setPosterPath(poster);
                                movieRepository.save(movie);
                        }

                        return movie;
                }

                return saveTmdbMovie(tmdbId);
        }

        // Save a new movie from TMDB.
        private Movie saveTmdbMovie(Long tmdbId)
                        throws IOException, InterruptedException {

                JsonNode data = getMovieDetails(tmdbId);

                String releaseDateText = data.path("release_date").asText("");

                if (releaseDateText.isBlank()) {
                        throw new IllegalArgumentException(
                                        "This movie has no release date in TMDB.");
                }

                Movie movie = new Movie();

                movie.setTmdbId(tmdbId);
                movie.setName(data.path("title").asText());
                movie.setReleaseDate(LocalDate.parse(releaseDateText));
                movie.setDescription(data.path("overview").asText(""));
                movie.setRunTime(data.path("runtime").asInt(0));

                String poster = findPosterPath(tmdbId);
                movie.setPosterPath(poster);

                String genre = StreamSupport
                                .stream(data.path("genres").spliterator(), false)
                                .map(g -> g.path("name").asText())
                                .collect(Collectors.joining(", "));

                movie.setGenre(genre.isBlank() ? "Unknown" : genre);

                return movieRepository.save(movie);
        }

        // Find an available poster from TMDB's poster gallery.
        private String findPosterPath(Long tmdbId)
                        throws IOException, InterruptedException {

                JsonNode images = objectMapper.readTree(
                                sendRequest(
                                                "/movie/" + tmdbId
                                                                + "/images?include_image_language=en,null"));

                JsonNode posters = images.path("posters");

                if (posters.isArray()) {
                        for (JsonNode poster : posters) {
                                String path = poster.path("file_path").asText("");

                                if (!path.isBlank()) {
                                        return path;
                                }
                        }
                }

                // Fall back to the poster path from movie details.
                JsonNode details = getMovieDetails(tmdbId);
                String fallback = details.path("poster_path").asText("");

                return fallback.isBlank() ? null : fallback;
        }

        // Update an existing movie's poster.
        public Movie updateMoviePoster(Integer movieId, Long tmdbId)
                        throws IOException, InterruptedException {

                Movie movie = movieRepository.findById(movieId)
                                .orElseThrow(() -> new IllegalArgumentException("Movie not found."));

                String poster = findPosterPath(tmdbId);

                if (poster == null) {
                        throw new IllegalArgumentException(
                                        "No poster available for this movie.");
                }

                movie.setPosterPath(poster);

                return movieRepository.save(movie);
        }

        public JsonNode getMovieCredits(Long tmdbId)
                        throws IOException, InterruptedException {

                return objectMapper.readTree(
                                sendRequest("/movie/" + tmdbId + "/credits?language=en-US"));
        }

        public String getMovieCastJson(Long tmdbId)
                        throws IOException, InterruptedException {

                JsonNode credits = getMovieCredits(tmdbId);
                return objectMapper.writeValueAsString(credits.path("cast"));
        }

        private String sendRequest(String endpoint)
                        throws IOException, InterruptedException {

                HttpRequest request = HttpRequest.newBuilder()
                                .uri(URI.create(baseUrl + endpoint))
                                .header("Authorization", "Bearer " + apiKey)
                                .header("accept", "application/json")
                                .GET()
                                .build();

                HttpResponse<String> response = client.send(
                                request,
                                HttpResponse.BodyHandlers.ofString());

                if (response.statusCode() != 200) {
                        throw new IllegalStateException(
                                        "TMDB request failed. Status: "
                                                        + response.statusCode());
                }

                return response.body();
        }
}
