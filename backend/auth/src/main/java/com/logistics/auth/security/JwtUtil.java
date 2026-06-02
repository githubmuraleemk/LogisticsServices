package com.logistics.auth.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import java.security.Key;

import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class JwtUtil {

    //private final String SECRET = "mySecretKey12345"; // move to config later
	private final String SECRET =  "mySuperSecureSecretKeyForJwtToken1234567890";
	private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    /*
	public String generateToken(String username) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuer("logistics-auth")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }
    
	
	public String generateToken(String username) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuer("logistics-auth")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
    */
	
	public String generateToken(Long userId, String username, String role, List<String> permissions,
            Long regionalId,
            Long branchId) {

	    return Jwts.builder()
	            .setSubject(username)
	            .claim("userId", userId)
	            .claim("role", role)
	            .claim("permissions", permissions)
	            .claim("regionalId", regionalId)   // ✅ add
	            .claim("branchId", branchId)       // ✅ add
	            .setIssuedAt(new Date())
	            .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
	            .signWith(key, SignatureAlgorithm.HS256)
	            .compact();
	}

    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    public boolean validateToken(String token) {
        try {
            getClaims(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    /*
    private Claims getClaims(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET)
                .parseClaimsJws(token)
                .getBody();
    }
    */
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    
    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    
    
}
