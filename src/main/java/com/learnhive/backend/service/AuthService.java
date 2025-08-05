package com.learnhive.backend.service;
import com.learnhive.backend.dto.AuthResponse;
import com.learnhive.backend.dto.LoginRequest;
import com.learnhive.backend.dto.SignupRequest;
import com.learnhive.backend.model.User;
import com.learnhive.backend.security.JwtUtil;
import com.learnhive.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtil jwtUtil;

    public AuthResponse login(LoginRequest loginRequest) {
        User user = userService.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!new BCryptPasswordEncoder().matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token);
    }

    public AuthResponse signup(SignupRequest Request) {
        SignupRequest request = null;
        userService.saveUser(request);
        String token = jwtUtil.generateToken(request.getEmail());
        return new AuthResponse(token);
    }
}

