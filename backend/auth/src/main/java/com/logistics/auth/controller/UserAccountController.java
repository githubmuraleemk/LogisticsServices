package com.logistics.auth.controller;

import com.logistics.auth.entity.UserAccount;
import com.logistics.auth.service.UserAccountService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

//@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/v1/users")

public class UserAccountController {

    private final UserAccountService service;

    public UserAccountController(UserAccountService service) {
        this.service = service;
    }

    
    @PreAuthorize("hasRole('SUPER_ADMIN') or hasAuthority('USER_CREATE')")    
    @PostMapping    
    public UserAccount createUser(@RequestBody UserAccount user) {
    	
    	if (user.getPassword() == null || user.getPassword().isBlank()) {
    	    throw new IllegalArgumentException("Password is required");
    	}
        return service.createUser(user);
    }

    @GetMapping("/{id}")
    public UserAccount getUser(@PathVariable Long id) {
        return service.getUserById(id);
    }

    @GetMapping
    public List<UserAccount> getAllUsers() {
        return service.getAllUsers();
    }

      
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {

        service.deleteUser(id);

        return ResponseEntity.ok(
            Map.of("message", "User deleted successfully")
        );
    }
    
    /*
    public String deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return "User deleted successfully";
    }
    */
    
 // ✅ NEW UPDATE API
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN') or hasAuthority('USER_UPDATE')")    
    public UserAccount updateUser(@PathVariable Long id,
                                 @RequestBody UserAccount user,
                                 @RequestParam Integer roleId,
                                 HttpServletRequest request) {
    	String authHeader = request.getHeader("Authorization");
        System.out.println("AUTH HEADER: " + authHeader);
        return service.updateUser(id, user, roleId);
    }
}
