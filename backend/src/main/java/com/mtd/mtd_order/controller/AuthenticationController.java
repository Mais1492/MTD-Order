package com.mtd.mtd_order.controller;

import com.mtd.mtd_order.dto.AuthRequest;
import com.mtd.mtd_order.dto.AuthResponse;
import com.mtd.mtd_order.mapper.UserMapper;
import com.mtd.mtd_order.model.MtdUser;
import com.mtd.mtd_order.repository.UserRepository;
import com.mtd.mtd_order.service.JwtService;
import com.mtd.mtd_order.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


/**
 * REST controller for authentication.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Autowired
    public AuthenticationController(AuthenticationManager authenticationManager,
                                    JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        }

    /**
     * Authentication endpoint.
     *
     * @param request AuthRequest containing userName and password
     * @return AuthResponse containing JWT token
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> authenticate(@RequestBody AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtService.generateToken((UserDetails) authentication.getPrincipal());

        return ResponseEntity.ok(new AuthResponse(token));
    }

}
