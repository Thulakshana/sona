package org.example.sona.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
    final String SECRET = "thulakshana-jwt-secret-key-2026-123456789";
    private final Key obj3=Keys.hmacShaKeyFor(SECRET.getBytes());

    public String genarate_token(String username){
        return Jwts.builder().setSubject(username).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis()+86400000)).signWith(obj3,SignatureAlgorithm.HS256).compact();

    }
    public String extract_token(String token){
        return Jwts.parser().verifyWith((javax.crypto.SecretKey)obj3).build().parseSignedClaims(token).getPayload().getSubject();
    }
    public boolean validation_token(String token){
        try{
            Jwts.parser().verifyWith((javax.crypto.SecretKey)obj3).build().parseSignedClaims(token);
            return true;
        }catch (Exception e){
            return false;
        }
    }


}
