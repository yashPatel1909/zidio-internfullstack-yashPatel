//package com.zidio.security;
//
//import java.util.Date;
//import java.util.jar.JarException;
//
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//
//import org.springframework.stereotype.Component;
//import io.jsonwebtoken.Claims;
//
//
//public class JWTUtil {
//
//    private static final String SECRET_KEY = "zidio_secret_key";
//	private static final long EXPIRATION_TIME = 86400000; 
//
//    public String generateToken(String email, String role) {
//        return Jwts.builder()
//                .setSubject(email)
//                .claim("role", role)
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // 1 hour
//                .signWith(SignatureAlgorithm.HS512, SECRET_KEY)
//                .compact();
//    }
//    
//    public String extractUsername(String token) {
//    	 return Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody().getSubject();
//    }
//
//    public String extractEmail(String token) {
//        return extractUsername(token); // or inline logic again
//    }
//    
//    public boolean validationToken(String token) throws JarException {
//    	Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token);
//		return true;
//    }
//
//}


















//
package com.zidio.security;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;

import java.util.Base64;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;


@Component
public class JWTUtil {

    @Value("${jwt.secret}")
    private String secretKeyBase64;

    @Value("${jwt.expiration}")
    private long expirationTime;

    
    
    private SecretKey getSigningKey() {
    // Generate a secure key for HS512
//      return Keys.secretKeyFor(SignatureAlgorithm.HS512);
//    	Keep it plain (no Base64 decoding)
//    	If you just want it to work quickly, treat the secret as a normal text string

    	
        return new SecretKeySpec(secretKeyBase64.getBytes(), "HmacSHA512");

    }

    public String generateToken(String email, String role) {
        return Jwts.builder()
            .setSubject(email)
            .claim("role", role)
            .claim("nameHint", "yashPatel1909")
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
            .signWith(getSigningKey(), SignatureAlgorithm.HS512) // 👈 use configured key
            .compact();
    }

    public String extractUsername(String token) {
        Claims claims = Jwts.parserBuilder()
            .setSigningKey(getSigningKey())
            .build()
            .parseClaimsJws(token)
            .getBody();
        return claims.getSubject();
    }

    public boolean validationToken(String token) {
        Jwts.parserBuilder()
            .setSigningKey(getSigningKey())
            .build()
            .parseClaimsJws(token);
        return true;
    }

    public String extractEmail(String token) {
        return extractUsername(token);
    }
      
    
    public Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
    
  

}

