package com.academic.noticeboard.service;

import com.academic.noticeboard.model.User;
import com.academic.noticeboard.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void seedAdmin() {
        if (!userRepository.existsByRole("ADMIN")) {
            User admin = new User(
                    "admin",
                    encoder.encode("admin123"),
                    "ADMIN",
                    "System Administrator"
            );
            userRepository.save(admin);
        }
    }

    public User register(String username, String password, String fullName) {
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists.");
        }

        User user = new User(
                username,
                encoder.encode(password),
                "STUDENT",
                fullName
        );
        return userRepository.save(user);
    }

    public User authenticate(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(user -> encoder.matches(password, user.getPassword()))
                .orElse(null);
    }
}
