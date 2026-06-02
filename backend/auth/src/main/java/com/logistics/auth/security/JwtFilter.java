package com.logistics.auth.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    /*
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {

            String token = header.substring(7);

            
            //if (!jwtUtil.validateToken(token)) {
            //    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
             //   return;
            //}
            
            
            if (jwtUtil.validateToken(token)) {

                String username = jwtUtil.extractUsername(token);
                
                System.out.println("*****JWT Filter executed");
                System.out.println("*****Token: " + token);
                System.out.println("*****Username: " + username);

                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                Collections.emptyList() // no roles yet
                        );

                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        filterChain.doFilter(request, response);
    }
    */
    
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {

            String token = header.substring(7);

            Claims claims = jwtUtil.extractAllClaims(token);

            String username = claims.getSubject();
            Long userId =
                    claims.get("userId", Long.class);
            String role = claims.get("role", String.class);
            List<String> permissions = claims.get("permissions", List.class);
            Long regionalId = claims.get("regionalId", Long.class);
            Long branchId = claims.get("branchId", Long.class);

            List<SimpleGrantedAuthority> authorities = new ArrayList<>();

            // Role → ROLE_ prefix required by Spring
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role));

            // Permissions
            if (permissions != null) {
                for (String perm : permissions) {
                    authorities.add(new SimpleGrantedAuthority(perm));
                }
            }
            
         // Create UserContext
            UserContext userContext = new UserContext(userId, username, 
            		regionalId, branchId, role);

            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(userContext, null, authorities);

            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        filterChain.doFilter(request, response);
    }
}
