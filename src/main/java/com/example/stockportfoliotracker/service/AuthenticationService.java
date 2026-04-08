package com.example.stockportfoliotracker.service;

import com.example.stockportfoliotracker.dto.APIResponseDTO;
import com.example.stockportfoliotracker.dto.LogInResponseDTO;
import com.example.stockportfoliotracker.dto.LogInDTO;
import com.example.stockportfoliotracker.dto.RegisterDTO;
import com.example.stockportfoliotracker.model.entity.User;
import com.example.stockportfoliotracker.repository.UserRepository;
import com.example.stockportfoliotracker.utilities.JWTUtility;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
public class AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTUtility jwtUtility;

    public AuthenticationService(UserRepository userRepository, PasswordEncoder passwordEncoder, JWTUtility jwtUtility) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtility = jwtUtility;
    }

    public APIResponseDTO register(@RequestBody @Valid RegisterDTO dto) {
        User user = new User();

        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        userRepository.save(user);

        return new APIResponseDTO("Successfully created user.");
    }

    public LogInResponseDTO login(@RequestBody @Valid LogInDTO dto) {
        Optional<User> user = Optional.of(userRepository.findByEmail(dto.getEmail()).orElseThrow());

        if (!passwordEncoder.matches(dto.getPassword(), user.get().getPassword())) {
            throw new RuntimeException("Invalid credentials.");
        }

        return new LogInResponseDTO(jwtUtility.generateToken(user.get().getEmail()));
    }
}
