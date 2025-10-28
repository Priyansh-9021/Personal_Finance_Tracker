package org.example.finance_tracker.auth;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import lombok.AllArgsConstructor;
import org.example.finance_tracker.entities.User;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@AllArgsConstructor
public class JwtService {
    private JwtConfig jwtConfig;
    public Jwt generateAccessToken(User user)
    {
        return generateAccessToken(user,jwtConfig.getAccessTokenExpiration());
    }

    public Jwt generateRefreshToken(User user)
    {
        return generateAccessToken(user,jwtConfig.getRefreshTokenExpiration());
    }


    private Jwt generateAccessToken(User user, long EXPIRATION_TIME) {
        var claims = Jwts.claims()
                .subject(user.getId().toString())
                .add("email", user.getEmail())
                .add("name",  user.getFirstName() + " " + user.getLastName())
                .add("role", user.getRole())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * EXPIRATION_TIME))
                .build();
        return new Jwt(claims,jwtConfig.getSecret());
    }


    // Inside JwtService.java
    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(jwtConfig.getSecret())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public Jwt parseToken(String token) {
        try {
            var claims = getClaims(token);
            return new Jwt(claims,jwtConfig.getSecret());
        }
        catch (JwtException e) {
            return null;
        }
    }
}
