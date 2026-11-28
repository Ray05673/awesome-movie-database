
package com.awesome.moviedatabase;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class Admin {

    @Bean
    public CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {
            if (userRepository.findByUserName("admin").isEmpty()) {

                User admin = new User();

                admin.setUserName("admin");
                admin.setEmail("admin@awesomemoviedatabase.com");
                admin.setPassword(
                        passwordEncoder.encode("ChangeMe123!"));
                admin.setRole("ADMIN");

                userRepository.save(admin);

                System.out.println("Admin account created!");
            }
        };
    }
}
