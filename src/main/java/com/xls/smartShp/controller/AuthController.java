package com.xls.smartShp.controller;

import com.xls.smartShp.Entity.User;
import com.xls.smartShp.dto.AuthResponse;
import com.xls.smartShp.dto.LoginRequest;
import com.xls.smartShp.repository.UserRepository;
import com.xls.smartShp.security.JwtService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;

    private final UserRepository userRepository;

    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request) {

        System.out.println("^^^^^^^");

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );

        System.out.println("^^^^^^^"+authentication);

        UserDetails userDetails =
                (UserDetails) authentication.getPrincipal();

        System.out.println("^^^^"+userDetails.getUsername());

        User user = userRepository.findByEmail(
                userDetails.getUsername()
        ).orElseThrow();

        String token = jwtService.generateToken(userDetails);

        AuthResponse response = new AuthResponse(
                token,
                user.getEmail(),
                user.getName(),
                user.getRole()
        );

        return ResponseEntity.ok(response);
    }
}