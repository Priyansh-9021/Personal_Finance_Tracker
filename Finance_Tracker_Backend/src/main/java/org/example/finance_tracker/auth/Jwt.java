package org.example.finance_tracker.auth;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.finance_tracker.entities.Role;

import javax.crypto.SecretKey;
import java.util.Date;

@AllArgsConstructor
public class Jwt {

    private Claims claims;
    private SecretKey secretKey;

    public boolean isExpired()
    {
        return claims.getExpiration().before(new Date());

    }

    public Long getId()
    {
        return Long.valueOf(claims.getSubject());
    }

    public Role getRole()
    {
        return Role.valueOf(claims.get("role", String.class));
    }

    public String toString()
    {
        return Jwts.builder().claims(claims).signWith(secretKey).compact();
    }
}
