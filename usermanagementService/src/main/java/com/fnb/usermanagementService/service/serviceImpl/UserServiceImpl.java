package com.fnb.usermanagementService.service.serviceImpl;

import com.fnb.usermanagementService.dto.request.LoginRequest;
import com.fnb.usermanagementService.dto.request.RegisterRequest;
import com.fnb.usermanagementService.dto.response.LoginResponse;
import com.fnb.usermanagementService.model.User;
import com.fnb.usermanagementService.repository.UserRepository;
import com.fnb.usermanagementService.security.jwtUtl;
import com.fnb.usermanagementService.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private  jwtUtl jwtUtl;

    @Autowired
    private AuthenticationManager manager;


    @Autowired
    private final PasswordEncoder passwordEncoder;


    @Override
    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exists");
        } else {
            User user = new User();
            user.setUsername(request.getUsername());
            user.setEmail(request.getEmail());
//            user.setPassword(request.getPassword());
            user.setPassword(passwordEncoder.encode(request.getPassword()));

            userRepository.save(user);
            return "User has been saved";
        }

    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Authentication auth = manager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new RuntimeException("user not found"));

        String token = jwtUtl.generateToken(request.getEmail());

        LoginResponse response = new LoginResponse();
        response.setToken(token);

        return response;
    }
}
