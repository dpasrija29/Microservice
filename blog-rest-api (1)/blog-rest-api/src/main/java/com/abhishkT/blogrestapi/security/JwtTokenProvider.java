package com.abhishkT.blogrestapi.security;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {
    //generate Token
    private String jwtSecret="87ed8805c0e3f289607d5cfdca7a13bd32243e5e5479d8cf3f71bfb641b0d82f";

    private Long jwtExpirationDate=604800L;
    public String generateToken(Authentication authentication){
        String username=authentication.getName();
        Date currentDate= new Date();
        Date expiredDAte=new Date(currentDate.getTime()+jwtExpirationDate);
        String token= Jwts.builder()
                .subject(username)
                .issuedAt(currentDate)
                .expiration(expiredDAte)
                .signWith(key())
                .compact();
        return token;
    }
    private Key key(){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }
    //get username from jwt token
    public String getUserName(String token){
        return Jwts.parser()
                .verifyWith((SecretKey) key())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
    //validate jwt token
   /*
   *  *token expire
    *invalid token
    *unsupported token
    *jwt class is null or empty
    *  */

    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith((SecretKey) key())
                    .build()
                    .parse(token);
            return true;
        } catch (MalformedJwtException exception) {
            throw new RuntimeException("Invalid Jwt Token");
        } catch (ExpiredJwtException exception) {
            throw new RuntimeException("expiration jwt Token");
        } catch (UnsupportedJwtException exception) {
            throw new RuntimeException("unsupported jwt token");
        } catch (IllegalArgumentException exception) {
            throw new RuntimeException("jwt claims string in null or empty");
        }
    }
}
