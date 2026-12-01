
package com.awesome.moviedatabase;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.security.crypto.password.PasswordEncoder;

@Controller
public class RegistrationControl {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationControl(UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String showRegistrationPage() {
        return "register";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/api/register")
    @ResponseBody
    public ResponseEntity<String> registerUser(
            @RequestBody Map<String, String> request) {

        String userName = request.get("userName");
        String email = request.get("email");
        String password = request.get("password");
        String confirmPassword = request.get("confirmPassword");

        if (userName == null || email == null ||
                password == null || confirmPassword == null ||
                userName.isBlank() || email.isBlank() ||
                password.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("All fields are required.");
        }

        if (userName.length() < 3) {
            return ResponseEntity.badRequest()
                    .body("Username must be at least 3 characters.");
        }

        if (password.length() < 8) {
            return ResponseEntity.badRequest()
                    .body("Password must be at least 8 characters.");
        }

        if (!password.equals(confirmPassword)) {
            return ResponseEntity.badRequest()
                    .body("Passwords do not match.");
        }

        if (userRepository.findByUserName(userName).isPresent()) {
            return ResponseEntity.badRequest()
                    .body("Username is already taken.");
        }

        if (userRepository.findByEmail(email).isPresent()) {
            return ResponseEntity.badRequest()
                    .body("Email is already registered.");
        }

        User user = new User();
        user.setUserName(userName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");

        userRepository.save(user);

        return ResponseEntity.ok("Account created successfully!");
    }
}
