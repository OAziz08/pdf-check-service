package com.example.pdfcheck.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

private final String SECRET =
"pdf-check-service-secret-key-2026";

private SecretKey key(){
return Keys.hmacShaKeyFor(
SECRET.getBytes()
);
}

public String generate(
String username
){

return Jwts.builder()
.subject(username)

.issuedAt(
new Date()
)

.expiration(
new Date(
System.currentTimeMillis()
+86400000
)
)

.signWith(
key()
)

.compact();

}

public String extract(
String token
){

return Jwts.parser()

.verifyWith(
key()
)

.build()

.parseSignedClaims(
token
)

.getPayload()

.getSubject();

}

}