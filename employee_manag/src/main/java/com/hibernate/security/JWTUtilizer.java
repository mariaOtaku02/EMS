package com.hibernate.security;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTUtilizer {
	private final String SECRET_KEY_STRING = "520b0196f90b164e42b6a7abe15ba876043b5ae88048a12712b195b403aeb82c";
	private final SecretKey key =Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());
	
	
	public String generateJWTToken(String username , String role ) {
		Map <String , Object> mp = new HashMap<>();
		mp.put("username", username);
		mp.put("role", role);
		return Jwts.builder()
			    .setClaims(mp)
			    .setSubject(username)
			    .setIssuedAt(new Date(System.currentTimeMillis()))
			    .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 2))
			    .signWith(key, SignatureAlgorithm.HS256)
			    .compact();
		
}
	public Map <String , String>validateToken(String  token){
		Map<String , String> res = new HashMap<>();
		try {
			Claims c = Jwts.parserBuilder()
					.setSigningKey(key)
					.build()
					.parseClaimsJws(token)
					.getBody();
			res.put("username",c.get("username", String.class));
			res.put("role",c.get("role" , String.class));
			res.put("code","200");
		}
		catch(ExpiredJwtException e) {
			res.put("code", "401");
			res.put("error", "token expired , please login again later");
			
		
	 }
		return res;
   }
}
