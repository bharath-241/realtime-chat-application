package com.bharath.realtime_chat_application.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bharath.realtime_chat_application.dto.LoginRequest;
import com.bharath.realtime_chat_application.dto.RegisterRequest;
import com.bharath.realtime_chat_application.entity.User;
import com.bharath.realtime_chat_application.entity.UserStatus;
import com.bharath.realtime_chat_application.repository.UserRepository;
import com.bharath.realtime_chat_application.security.JwtUtil;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public String register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already exists";
        }

        User user = new User();
                user.setUsername(request.getUsername());
                user.setEmail(request.getEmail());
                user.setPassword(passwordEncoder.encode(request.getPassword()));
                user.setStatus(UserStatus.OFFLINE);
                

        userRepository.save(user);

        return "User Registered Successfully";
    }

    public String login(LoginRequest request) {

        Optional<User> optionalUser =
                userRepository.findByEmail(request.getEmail());

        if (optionalUser.isEmpty()) {
            return null;
        }

        User user = optionalUser.get();

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {
            return null;
        }

        return jwtUtil.generateToken(user.getEmail());
    }
}