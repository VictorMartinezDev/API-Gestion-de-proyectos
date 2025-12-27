package com.practica.gestionproyectos.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.spec.SecretKeySpec;
import java.security.Key;
import java.util.Date;

@Component
public class JWTGenerator {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private long expiration;

    public String generateToken(Authentication authentication) {

        //Obtenemos el usuario dle objeto autenticación
        String user = authentication.getName();

        //Obtenemos la fecha de emision y expiración
        Date now = new Date();
        Date expirationDate = new Date(now.getTime() + expiration);

        //Creamos la firma criptografica
        //Comvertimos nuestra secretKey en un objeto Key
        Key key = Keys.hmacShaKeyFor(secretKey.getBytes());

        //Construimos el token
        String token = Jwts.builder()
                .setSubject(user) //A quien pertenece el token
                .setIssuedAt(now) //Cuando se crea el token
                .setExpiration(expirationDate) //Cuando expira el token
                .signWith(key,  SignatureAlgorithm.HS512)//Firma con la clave y el algoritmo
                .compact();
        return token;
    }

    //Método para extraer el Username (Email) del token
    public String getUsernameFromJWT(String token) {
        // Volvemos a generar la clave para poder desencriptar
        Key key = Keys.hmacShaKeyFor(secretKey.getBytes());

        // Parseamos (leemos) el token
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key) // Le pasamos la clave para verificar la firma
                .build()
                .parseClaimsJws(token) // Leemos el token
                .getBody(); // Obtenemos el cuerpo (donde están los datos)

        return claims.getSubject(); // Devolvemos el "Subject" (que era el username)
    }

    //Método para validar si el token es real y no ha expirado
    public boolean validateToken(String token) {
        try {
            // Generamos la clave
            Key key = Keys.hmacShaKeyFor(secretKey.getBytes());

            // Intentamos leer el token. Si el token está mal formado,
            // la firma no coincide o ya expiró, esta línea lanzará una excepción.
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);

            // Si pasa la línea anterior sin explotar, el token es válido
            return true;
        } catch (Exception ex) {

            System.out.println("Token inválido: " + ex.getMessage());
            return false;
        }
    }
}
