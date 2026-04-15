package com.jakgu.shareidea.service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.jakgu.shareidea.model.User;
import com.jakgu.shareidea.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public long countAllUsers() {
        return userRepository.count();
    }
    private final PasswordEncoder passwordEncoder;

    public User register(String nick, String info, String username, String rawPassword) {

        if (userRepository.existsByNick(nick)) {
            throw new IllegalArgumentException("That nickname is already taken.");
        }

        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("That login is already taken.");
        }

        User user = User.builder()
                .nick(nick)
                .info(info)
                .username(username)
                .password(passwordEncoder.encode(rawPassword))
                .role("ROLE_USER")
                .build();

        return userRepository.save(user);
    }

    public void createAdmin() {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User user = User.builder()
                    .nick("admin")
                    .info("admin")
                    .username("admin")
                    .password(passwordEncoder.encode("admin"))
                    .role("ROLE_ADMIN")
                    .build();
            userRepository.save(user);
        }
    }
}