package com.berkhanmildan.stajprojesi.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    // Bu anahtar, token'ları imzalamak için kullanılır. Güçlü ve gizli olmalıdır.
    // Gerçek bir uygulamada bu değeri application.properties'den almalıyız.
    private static final String SECRET_KEY = "BURAYA_KENDI_GIZLI_ANAHTARINIZI_KOYUN_ORNEGIN_ONLINE_GENERATOR_KULLANIN";

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }


    public String generateToken(UserDetails userDetails) {
      
        return generateToken(userDetails.getUsername());
    }
 // Verilen kullanıcı bilgilerini 24 saat geçerli olacak şekilde yeni bir JWT oluşturur. 
 // Token'ın içine kullanıcı adını, başlangıç/bitiş zamanını ekledim ve HS256 algoritmasıyla imzalayarak güvenli bir metin olarak geri döndürdüm.
 public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
     return Jwts.builder()
             .setClaims(extraClaims)
             .setSubject(userDetails.getUsername())
             .setIssuedAt(new Date(System.currentTimeMillis()))
             .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 24)) // 24 saat geçerli
             .signWith(getSignInKey(), SignatureAlgorithm.HS256)
             .compact();
 }
//Sadece kullanıcı adını parametre olarak alır ve herhangi bir ek veri içermeyen 24 saat geçerli bir JWT oluşturur.
//Token kullanıcı adını, başlangıç/bitiş zamanını içerir ve HS256 ile imzalanarak güvenli bir metin olarak döndürülür.
public String generateToken(String username) {
  Map<String, Object> claims = new HashMap<>();
  return Jwts.builder()
          .setClaims(claims)
          .setSubject(username)
          .setIssuedAt(new Date(System.currentTimeMillis()))
          .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 24)) // 24 saat geçerli
          .signWith(getSignInKey(), SignatureAlgorithm.HS256)
          .compact();
}

//Verilen tokenın hem kullanıcı adının doğru olup olmadığını hem de süresinin dolup dolmadığını kontrol ederek tokenın geçerliliğini doğrular.
public boolean isTokenValid(String token, UserDetails userDetails) {
 final String username = extractUsername(token);
 return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
}

//Token'ın içindeki son kullanma tarihini alıp, bu tarihin şimdiki zamandan önce olup olmadığını kontrol ederek tokenın süresinin geçip geçmediğini belirler.
private boolean isTokenExpired(String token) {
 return extractExpiration(token).before(new Date());
}

//Verilen tokenın içinden sadece son kullanma tarihi bilgisini çekip bir Date nesnesi olarak döndürür.
private Date extractExpiration(String token) {
 return extractClaim(token, Claims::getExpiration);
}

//Gizli anahtarı kullanarak tokenı ayrıştırır ve içindeki tüm bilgileri bir Claims nesnesi olarak döndürür.
private Claims extractAllClaims(String token) {
 return Jwts.parserBuilder()
         .setSigningKey(getSignInKey())
         .build()
         .parseClaimsJws(token)
         .getBody();
}

//Base64 formatındaki gizli anahtarı (SECRET_KEY) çözerek, token'ı imzalamak ve doğrulamak için kullanılacak güvenli bir Key nesnesi oluşturur.
private Key getSignInKey() {
 byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
 return Keys.hmacShaKeyFor(keyBytes);
}
}