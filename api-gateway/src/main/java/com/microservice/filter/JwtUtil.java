package com.microservice.filter;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

@Component
public class JwtUtil {

	public static final String SECRET = "5367566B59703373367639792F423F4528482B4D6251655468576D5A71347437";

	public boolean validateToken(String token) {
		try {
			Claims claims = extractClaims(token);
			return claims.getSubject() != null;
		} catch (Exception e) {
			return false;
		}
	}

	public Claims extractClaims(String token) {
		return Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token).getBody();
	}
}
