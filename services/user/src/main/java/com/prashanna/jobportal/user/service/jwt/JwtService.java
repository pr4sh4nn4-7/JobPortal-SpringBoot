package com.prashanna.jobportal.user.service.jwt;

import java.security.PublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.sql.Date;
import java.time.Instant;
import java.util.function.Function;

import com.prashanna.jobportal.user.payload.JwtProperties;
import com.prashanna.jobportal.user.service.CustomUserPrincipal;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JwtService {

    private final PublicKey publicKey;
    private final RSAPrivateKey privateKey;
    private final JwtProperties jwtProperties;

    public String generateJwt(CustomUserPrincipal user) {
        String jwt = Jwts.builder()
                .header()
                .keyId("auth-key-1")
                .and()
                .subject(user.getUsername())
                .claim("uid", user.id())
                .claim("role", user.role())
                .issuer(jwtProperties.getIssuer())
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(Instant.now().plus(jwtProperties.getExpiration())))
                .signWith(privateKey, Jwts.SIG.RS256)
                .compact();

        return jwt;
    }

    public String getUserName(String token) {
        return extractClaim(token, Claims::getSubject);

    }

    public String getRole(String token) {
        return extractClaim(token, claims -> claims.get("role", String.class));
    }

    public boolean isExpired(String token) {
        try {
            return extractClaim(token, Claims::getExpiration).before(Date.from(Instant.now()));
        } catch (ExpiredJwtException e) {
            return true;
        }
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith((PublicKey) publicKey)
                .requireIssuer(jwtProperties.getIssuer())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public <T> T extractClaim(
            String token,
            Function<Claims, T> claimsResolver) {

        Claims claims = extractAllClaims(token);

        return claimsResolver.apply(claims);
    }

}
