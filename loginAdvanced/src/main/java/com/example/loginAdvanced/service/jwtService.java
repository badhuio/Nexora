
package com.example.loginAdvanced.service;

import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;
import io.jsonwebtoken.Claims;

@Service
public class jwtService {

    SecretKey secretKey = Jwts.SIG.HS256.key().build();

    public String buildJwtToken(Map<String, Object> jwtData) {

        return Jwts.builder()
                .header()
                .type("JWT")
                .keyId("key-1")
                .and()
                .issuer("Nexora")
                .subject((String) jwtData.get("email"))  //Need email of user
                .audience().add("Nexora-API")
                .and()
                .issuedAt(new Date()) //Need login date
                .expiration(new Date(System.currentTimeMillis() + 15 * 1000)) //Need issuedAt date and time
                .notBefore(new Date()) //Need login time
                .claim("role", jwtData.get("role")) //Need roles (default all login get "user role" but 1 admin must set "role as admin" manually developer does)
                .signWith(secretKey) //secret Key
                .compact();
    }

    public Claims verifyJwtToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .requireIssuer("Nexora")
                .requireAudience("Nexora-API")
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public ResponseCookie saveJwtCookie(String token) {
        return ResponseCookie.from("jwt", token)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(15)
                .sameSite("Strict")
                .build();


    }
}

