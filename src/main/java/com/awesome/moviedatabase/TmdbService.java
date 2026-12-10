
package com.awesome.moviedatabase;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class TmdbService {

        @Value("${tmdb.api.base-url}")
        private String baseUrl;

        @Value("${tmdb.api.key}")
        private String apiKey;

        private final HttpClient client = HttpClient.newHttpClient();

        private final ObjectMapper objectMapper = new ObjectMapper();

        @Autowired
        private MovieRepository movieRepository;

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

                String jsonResponse = sendRequest(
                                "/movie/" + tmdbId + "?language=en-US");

                return objectMapper.readTree(jsonResponse);
        }

        public String getMovieDetailsJson(Long tmdbId)
                        throws IOException, InterruptedException {

                String jsonResponse = sendRequest(
                                "/movie/" + tmdbId + "?language=en-US");

                return jsonResponse;
        }

        public Movie importMovie(Long tmdbId)
                        throws IOException, InterruptedException {

                if (movieRepository.existsByTmdbId(tmdbId)) {
                        throw new IllegalArgumentException(
                                        "This movie has already been imported.");
                }

                JsonNode movieData = getMovieDetails(tmdbId);

                Movie movie = new Movie();
                movie.setTmdbId(tmdbId);
                movie.setName(movieData.path("title").asText());
                movie.setReleaseDate(LocalDate.parse(movieData.path("release_date").asText()));
                movie.setDescription(movieData.path("overview").asText());
                movie.setRunTime(movieData.path("runtime").asInt());
                movie.setPosterPath(movieData.path("poster_path").asText());
                movie.setGenre(
                                StreamSupport.stream(movieData.path("genres").spliterator(), false)
                                                .map(genre -> genre.path("name").asText())
                                                .collect(Collectors.joining(", ")));

                return movieRepository.save(movie);
        }

        public Movie updateMoviePoster(Integer movieId, Long tmdbId)
                        throws IOException, InterruptedException {

                Movie movie = movieRepository.findById(movieId)
                                .orElseThrow(() -> new IllegalArgumentException("Movie not found."));

                JsonNode movieData = getMovieDetails(tmdbId);

                String posterPath = movieData.path("poster_path").asText();

                if (posterPath == null || posterPath.isBlank()) {
                        throw new IllegalArgumentException("No poster available for this movie.");
                }

                movie.setPosterPath(posterPath);

                return movieRepository.save(movie);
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

        public JsonNode getMovieCredits(Long tmdbId)
                        throws IOException, InterruptedException {

                String jsonResponse = sendRequest(
                                "/movie/" + tmdbId + "/credits?language=en-US");

                return objectMapper.readTree(jsonResponse);
        }

        public String getMovieCastJson(Long tmdbId)
                        throws IOException, InterruptedException {

                JsonNode credits = getMovieCredits(tmdbId);

                JsonNode cast = credits.path("cast");

                return objectMapper.writeValueAsString(cast);
        }
}
