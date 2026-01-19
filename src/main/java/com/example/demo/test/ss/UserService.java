package com.example.demo.test.ss;

import com.example.demo.exception.ApplicationException;
import com.example.demo.services.UUIDGeneratorService;
import com.example.demo.test.User;
import com.example.demo.test.repo.RegisterRequest;
import com.example.demo.test.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UUIDGeneratorService uuidGeneratorService;

    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ApplicationException("Email already registered");
        }
        User user = new User();
        user.setId(uuidGeneratorService.generateUUID(1));
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        userRepository.save(user);
    }
}
