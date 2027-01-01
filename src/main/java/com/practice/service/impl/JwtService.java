package com.practice.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
    private String secretKey = "8f7c3b8a9f3e2f9b1d4a6c5e3f7b8a9c1d2e3f4a5b6c7d8e9f0a1b2c3d4e5f6";

    // Uncomment while deploying

//    public JwtService() {
//	KeyGenerator keyGenerator;
//	try {
//	    keyGenerator = KeyGenerator.getInstance("HmacSHA256");
//	    SecretKey key = keyGenerator.generateKey();
//	    secretKey = Base64.getEncoder().encodeToString(key.getEncoded());
//	} catch (NoSuchAlgorithmException e) {
//	    e.printStackTrace();
//	}
//
//    }

    public String generateToken(String username) {

	Map<String, Object> claims = new HashMap<>();

	return Jwts.builder().claims().add(claims).subject(username).issuedAt(new Date(System.currentTimeMillis()))
		.expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 100)).and().signWith(getKey()).compact();
    }

    public SecretKey getKey() {
	return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKey));
    }

    public String extractUserName(String token) {
	return extractClaim(token, Claims::getSubject);
    }

    public boolean validateToken(String token, UserDetails userDetails) {
	final String userName = extractUserName(token);
	return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
	final Claims claims = extractAllClaims(token);
	return claimResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
	return Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token).getPayload();
    }

    private boolean isTokenExpired(String token) {
	return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
	return extractClaim(token, Claims::getExpiration);
    }

}
