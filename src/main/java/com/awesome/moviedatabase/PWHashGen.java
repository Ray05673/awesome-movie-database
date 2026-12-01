
package com.awesome.moviedatabase;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PWHashGen implements CommandLineRunner {

    @Override
    public void run(String... args) {
        String newPassword = "REPLACE_WITH_YOUR_NEW_PASSWORD";

        String hashedPassword = new BCryptPasswordEncoder().encode(newPassword);

        System.out.println("admin: " + hashedPassword);
    }
}
