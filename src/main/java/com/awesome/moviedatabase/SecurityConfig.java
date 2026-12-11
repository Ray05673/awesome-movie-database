
package com.awesome.moviedatabase;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/api/users/**").hasRole("ADMIN")
                        .requestMatchers("/admin-streaming-services.html").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/tmdb/import/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/tmdb/update-poster/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/tmdb/**").permitAll()

                        .requestMatchers(HttpMethod.GET, "/api/movies", "/api/movies/**").permitAll()

                        // Allow logged-in users to import TMDB movies.
                        // This must come BEFORE the general admin-only movie POST rule.
                        .requestMatchers(HttpMethod.POST, "/api/movies/tmdb/import/**").authenticated()

                        // Keep regular movie management restricted to administrators.
                        .requestMatchers(HttpMethod.POST, "/api/movies/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/movies/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/movies/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/people/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/people/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/people/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/streaming-services/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/streaming-services/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/streaming-services/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/theaters/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/theaters/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/theaters/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/reviews/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/reviews").authenticated()

                        .requestMatchers(HttpMethod.GET, "/api/discussions/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/discussions/**").authenticated()

                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/register",
                                "/login",
                                "/api/register",
                                "/api/csrf",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/movie-details",
                                "/tmdb-details",
                                "/people.html",
                                "/person-details.html",
                                "/api/people/**",
                                "/api/streaming-services/**",
                                "/api/theaters/**",
                                "/api/auth/status")
                        .permitAll()

                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginPage("/login")
                        .successHandler(customSuccessHandler())
                        .permitAll());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationSuccessHandler customSuccessHandler() {
        return (request, response, authentication) -> {

            boolean isAdmin = authentication.getAuthorities()
                    .stream()
                    .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));

            if (isAdmin) {
                response.sendRedirect("/admin/dashboard");
            } else {
                response.sendRedirect("/");
            }
        };
    }
}
