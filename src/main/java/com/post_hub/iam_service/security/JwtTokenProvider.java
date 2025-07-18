package com.post_hub.iam_service.security;

import com.post_hub.iam_service.model.entities.Role;
import com.post_hub.iam_service.model.entities.User;
import com.post_hub.iam_service.service.model.AuthentificationConstants;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Component
public class JwtTokenProvider {

    private final SecretKey secretKey; // ключ для подписи или валидации JWT
    private final Long jwtValidityInMilliseconds; // время жизни токена

    public JwtTokenProvider(@Value("${jwt.secret}") String secret,
                            @Value("${jwt.expiration:3600000}") long jwtValidityInMilliseconds) {
        this.secretKey = getKey(secret);
        // метод getKey декодирует строку

        this.jwtValidityInMilliseconds = jwtValidityInMilliseconds;
    }

    public String generateToken(@NonNull User user) {

        Map<String, Object> claims = new HashMap<>();
        claims.put(AuthentificationConstants.USER_ID, user.getId());
        claims.put(AuthentificationConstants.USERNAME, user.getUsername());
        claims.put(AuthentificationConstants.USER_EMAIL, user.getEmail());
        claims.put(AuthentificationConstants.USER_REGISTRATION_STATUS, user.getRegistrationStatus().name());
        claims.put(AuthentificationConstants.LAST_UPDATE, LocalDateTime.now().toString());
        // создаём мапу для произвольных данных и наполняем её

        List<String> rolesList = user.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.toList());
        claims.put(AuthentificationConstants.ROLE, rolesList);
        // преобразуем список ролей пользователя в список строк и кладём в мапу (клейм)

        return createToken(claims, user.getEmail());
        // возвращаем createToken, где происходит подпись и сборка JWT
    }

    public String refreshToken(String token) {

        Claims claims = getAllClaimsFromToken(token); // читаем все клеймы
        return createToken(claims, claims.getSubject()); // создаём новый токен с теми же данными
    }

    public boolean validateToken(String token) {

        try {
            Jws<Claims> claims = Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token);
            return !claims.getBody().getExpiration().before(new Date());
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public String getUsername(String token) {

        Claims claims = getAllClaimsFromToken(token);
        return claims.get(AuthentificationConstants.USERNAME, String.class);
        // теперь можно узнать имя любого авторизованного пользователя, просто передав JWT токен
    }

    public String getUserId(String token) {

        Claims claims = getAllClaimsFromToken(token);
        return String.valueOf(claims.get(AuthentificationConstants.USER_ID));
        // теперь можно узнать айди любого авторизованного пользователя, просто передав JWT токен
    }

    public List<String> getRoles(String token) {
        return getAllClaimsFromToken(token).get(AuthentificationConstants.ROLE, List.class);
        // достаём список ролей по ключу ROLE
    }

    private Claims getAllClaimsFromToken(String token) {

        try {
            return Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (ExpiredJwtException e) {
            return e.getClaims();
        }
    }

    private SecretKey getKey(String secretKey64) {

        byte[] decode64 = Decoders.BASE64.decode(secretKey64);
        return Keys.hmacShaKeyFor(decode64);
    }
    // дешифрует Base64-строку в байты и преобразует в SecretKey для HMAC.

    private String createToken(Map<String, Object> claims, String subject) {

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtValidityInMilliseconds))
                .signWith(secretKey, SignatureAlgorithm.HS512)
                .compact();
    }
}