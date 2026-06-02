package com.logistics.auth.service;

import com.logistics.auth.entity.Role;
import com.logistics.auth.entity.UserAccount;
import com.logistics.auth.exception.DuplicateResourceException;
import com.logistics.auth.exception.ResourceNotFoundException;
import com.logistics.auth.repository.RoleRepository;
import com.logistics.auth.repository.UserAccountRepository;
import com.logistics.auth.security.UserContext;
import com.logistics.auth.util.SecurityUtil;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserAccountService {

    private final UserAccountRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder passwordEncoder;
   

    public UserAccountService(UserAccountRepository userRepo, RoleRepository roleRepo, 
    		PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
        this.passwordEncoder = passwordEncoder;        
    }
    
    

    /*
    public UserAccount createUser(UserAccount user, Integer roleId) {

        if (userRepo.existsByUsername(user.getUsername())) {
            throw new DuplicateResourceException("Username already exists");
        }

        Role role = roleRepo.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        user.setRole(role);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setCreatedDate(LocalDateTime.now());

        return userRepo.save(user);
    }
    */
    
    public UserAccount createUser(UserAccount user) {

        // 🔹 Username validation
        if (userRepo.existsByUsername(user.getUsername())) {
            throw new DuplicateResourceException("Username already exists");
        }

        // 🔹 Validate role from request body
        if (user.getRole() == null || user.getRole().getRoleId() == null) {
            throw new ResourceNotFoundException("Role is required");
        }

        // 🔹 Fetch role from DB
        Role role = roleRepo.findById(user.getRole().getRoleId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found"));

        // 🔹 Set managed role entity
        user.setRole(role);

        // 🔹 Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 🔹 Audit fields
        user.setCreatedDate(LocalDateTime.now());

        // 🔹 Save
        return userRepo.save(user);
    }

    public UserAccount getUserById(Long userId) {
        return userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    /*
    public List<UserAccount> getAllUsers() {
        return userRepo.findAll();
    }
    */
    
    public List<UserAccount> getAllUsers() {

        UserContext user = SecurityUtil.getCurrentUser();
        
        if (SecurityUtil.isSuperAdmin()) {
            return userRepo.findAll();
        } else {
            return userRepo.findByBranchId(user.getBranchId());
        }

        //return userRepo.findByBranchId(user.getBranchId());
    }

    public void deleteUser(Long userId) {
        UserAccount user = getUserById(userId);
        userRepo.delete(user);
    }
    
    
    public UserAccount updateUser(Long id, UserAccount user, Integer roleId) {

        UserAccount existing = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔹 Update basic fields
        existing.setUsername(user.getUsername());
        existing.setStatus(user.getStatus());
        existing.setRegionalId(user.getRegionalId());
        existing.setBranchId(user.getBranchId());

        // 🔹 Update password ONLY if provided
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            existing.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        // 🔹 Update role
        Role role = roleRepo.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        existing.setRole(role);

        return userRepo.save(existing);
    }
}
