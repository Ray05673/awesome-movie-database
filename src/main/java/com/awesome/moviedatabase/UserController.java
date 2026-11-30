
package com.awesome.moviedatabase;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id) {

        User user = userRepository.findById(id).orElse(null);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        if ("ADMIN".equals(user.getRole())) {
            return ResponseEntity.badRequest()
                    .body("Administrator accounts cannot be deleted here.");
        }

        userRepository.delete(user);

        return ResponseEntity.ok("User deleted successfully.");
    }
}
