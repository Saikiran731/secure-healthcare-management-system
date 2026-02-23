package com.healthcare.security.jwt;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;
@Component
public class JwtTokenProvider {
private final Key key=Keys.secretKeyFor(SignatureAlgorithm.HS256);
public String generate(String username){
return Jwts.builder().setSubject(username)
.setIssuedAt(new Date())
.setExpiration(new Date(System.currentTimeMillis()+3600000))
.signWith(key).compact();
}
}