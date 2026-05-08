package com.ithema.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtUtil {

    private static final String SECRET =
            "smart-tourism-smart-tourism-123456";

    private static final SecretKey KEY =
            Keys.hmacShaKeyFor(
                    SECRET.getBytes()
            );

    public static String createToken(
            Long userId,
            String username
    ) {

        Map<String, Object> claims =
                new HashMap<>();

        claims.put("userId", userId);
        claims.put("username", username);

        return Jwts.builder()
                .claims(claims)
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 7 * 24 * 60 * 60 * 1000
                        )
                )
                .signWith(KEY)
                .compact();
    }

    public static Claims parseToken(
            String token
    ) {

        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}