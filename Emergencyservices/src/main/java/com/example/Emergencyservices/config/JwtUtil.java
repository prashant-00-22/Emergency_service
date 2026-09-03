package com.example.Emergencyservices.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.function.Function;

@Component
public class JwtUtil {


@Value("${jwt.secret}")
private String secret;

public static final long JWT_TOKEN_VALIDITY = 1000 * 60 * 60 * 24;

public String generateToken(String email) {
    return Jwts.builder()
            .setSubject(email)
            .setIssuedAt(new Date(System.currentTimeMillis()))
            .setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY))
            .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
            .compact();
}

public String extractUsername(String token) {
    return extractClaim(token, Claims::getSubject);
}

public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
    final Claims claims = extractAllClaims(token);
    return claimsResolver.apply(claims);
}

private Claims extractAllClaims(String token) {
    return Jwts.parserBuilder()   // ✅ FIXED
            .setSigningKey(Keys.hmacShaKeyFor(secret.getBytes()))  // ✅ FIXED
            .build()
            .parseClaimsJws(token)
            .getBody();
}

public Boolean validateToken(String token, UserDetails userDetails) {
    try {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    } catch (Exception e) {
        return false;
    }
}

private Boolean isTokenExpired(String token) {
    return extractExpiration(token).before(new Date());
}

public Date extractExpiration(String token) {
    return extractClaim(token, Claims::getExpiration);
}


}
