package udemy.app.tareas.services;

import java.util.Date;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import udemy.app.tareas.persistence.entities.Usuario;

@Service
public class JwtServiceImple implements JwtService {

    @Value("${application.security.jwt.secret-key}")
    private String secretKey;

    @Value("${application.security.jwt.expiration}")
    private Long jwtExpiration;

    @Value("${application.security.jwt.refresh-token.expiration}")
    private Long refreshExpiration;

    @Override
    public String generateToken(Usuario usuario) {
        return buildToken(usuario, jwtExpiration);
    }

        @Override
    public String generateRefreshToken(Usuario usuario) {
        return buildToken(usuario, jwtExpiration);
    }
    

    // ! Explicar mas adelante pendiente
    // Construye el JWT: identidad (id/subject), claims extra, fechas y firma con la clave secreta
    private String buildToken(Usuario usuario, long expiration) {
        return Jwts.builder()
                .setClaims(Map.of("name", usuario.getNombre()))
                .setId(String.valueOf(usuario.getId()))
                .setSubject(usuario.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSignInKey())
                .compact();
    }

    private SecretKey getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    //dice que hace uso de librerias que agrego para el usso de tokens, como fue y donde
    @Override
    public String extractUsername(String token) {
        
        Claims jwtToken = Jwts.parserBuilder()
            .setSigningKey(getSignInKey())
            .build()
            .parseClaimsJws(token)
            .getBody();
        return jwtToken.getSubject();
    }

    @Override
    public boolean isTokenValid(String token, Usuario usuario) {
        String username = extractUsername(token);

        return username.equals(usuario.getUsername()) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token){
        return extracExpiration(token).before(new Date());
    }

    private Date extracExpiration(String token){

        Claims jwtToken = Jwts.parserBuilder()
            .setSigningKey(getSignInKey())
            .build()
            .parseClaimsJws(token)
            .getBody();
        return jwtToken.getExpiration();
    }



}
