package com.ticketBooking.userProfile.Config;

import com.ticketBooking.userProfile.Enum.Role;
import io.jsonwebtoken.Jwts;
import org.springframework.context.annotation.Bean;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;
import io.jsonwebtoken.security.Keys;


@Component
public class JwtService {

    private final SecretKey key =
            Keys.hmacShaKeyFor("my-super-secret-key-which-is-long".getBytes());

    public String generateToken(Long userId, List<Role> roles) {
        return Jwts.builder()
                .setSubject(String.valueOf(userId))
                .claim("roles", roles)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600_000))
                .signWith(key)
                .compact();
    }


}
