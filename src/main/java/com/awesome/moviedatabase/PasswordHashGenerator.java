package com.awesome.moviedatabase;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHashGenerator {

    public static void main(String[] args) {

        String newPassword = "admin";

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String hash = encoder.encode(newPassword);

        System.out.println("Generated hash: " + hash);
        System.out.println("Password verified: "
                + encoder.matches(newPassword, hash));
    }
}
