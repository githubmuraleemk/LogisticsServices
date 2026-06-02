package com.logistics.auth.controller;

import com.logistics.auth.dto.LoginRequest;
import com.logistics.auth.dto.LoginResponse;
import com.logistics.auth.service.AuthService;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        String token = service.login(request);
        return new LoginResponse(token);
    }
    
    @GetMapping("/debug")
    public String debug(Authentication auth) {
        return auth.getAuthorities().toString();
    }
    
    @GetMapping("/whoami")
    public String whoami(
            @RequestHeader("X-User") String user,
            @RequestHeader("X-Role") String role,
            @RequestHeader("X-Branch") String branch,
            @RequestHeader("X-Region") String region) {

        return user + " | " + role + " | " + branch + " | " + region;
    }
}
