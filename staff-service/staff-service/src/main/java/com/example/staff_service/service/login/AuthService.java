package com.example.staff_service.service.login;

import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;
import com.example.staff_service.dto.login.AuthResponse;
import com.example.staff_service.dto.login.LoginRequest;
import com.example.staff_service.jwt.JwtService;
import com.example.staff_service.repository.login.StaffRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

@Service
public class AuthService {
    
    private final StaffRepository staffRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    
    public AuthService(StaffRepository staffRepository, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.staffRepository = staffRepository;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        UserDetails user = staffRepository.findByUsername(request.getUsername()).orElseThrow(); //esto esta bien? 
        String token = jwtService.getToken(user);
        return AuthResponse.builder().token(token).build();
    }

   
}