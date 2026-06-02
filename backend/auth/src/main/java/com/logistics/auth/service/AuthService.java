package com.logistics.auth.service;

import com.logistics.auth.dto.LoginRequest;
import com.logistics.auth.entity.UserAccount;
import com.logistics.auth.exception.InvalidCredentialsException;
import com.logistics.auth.exception.ResourceNotFoundException;
import com.logistics.auth.repository.RolePermissionRepository;
import com.logistics.auth.repository.UserAccountRepository;
import com.logistics.auth.security.JwtUtil;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserAccountRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final RolePermissionRepository rolePermissionRepository;
    private Long userId;

    public AuthService(UserAccountRepository userRepo,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil,
                       RolePermissionRepository rolePermissionRepository) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.rolePermissionRepository = rolePermissionRepository;
    }

    public String login(LoginRequest request) {

        UserAccount user = userRepo.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid username"));

        /*
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        */
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
        	throw new InvalidCredentialsException("Invalid username or password");
        }
        
        String roleName = user.getRole().getRoleName();

        List<String> permissions =
                rolePermissionRepository.findPermissionsByRoleId(user.getRole().getRoleId());

        //return jwtUtil.generateToken(user.getUsername());
        return jwtUtil.generateToken(user.getUserId(),user.getUsername(), roleName, permissions,
                user.getRegionalId(),
                user.getBranchId());
    }
}
