package com.practica.gestionproyectos.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    private final JWTGenerator tokenGenerator;

    private final CustomUserDetailsService customUserDetailsService;

    public JwtAuthenticationFilter(JWTGenerator tokenGenerator, CustomUserDetailsService customUserDetailsService) {
        this.tokenGenerator = tokenGenerator;
        this.customUserDetailsService = customUserDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // 1. Obtener el token de la solicitud (Header: "Authorization")
        String token = getJwtFromRequest(request);

        // 2. Validar el token usando nuestra clase JWTGenerator
        if(StringUtils.hasText(token) && tokenGenerator.validateToken(token)) {

            // 3. Obtener el username del token
            String username = tokenGenerator.getUsernameFromJWT(token);

            // 4. Cargar los detalles del usuario asociado a ese token
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

            // 5. Crear objeto de autenticación
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities());

            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

            // 6. ESTABLECER LA AUTENTICACIÓN EN EL CONTEXTO DE SPRING SECURITY
            // (Aquí es donde Spring dice: "Ah, ok, este usuario ya está logueado")
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }

        // 7. Continuar con la cadena de filtros (dejar pasar la petición al Controller)
        filterChain.doFilter(request, response);
    }

    // Método auxiliar para limpiar el string del header
    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        // El token viene así: "Bearer eyJhbGciOiJIUzUxMiJ9..."
        // Necesitamos quitar la palabra "Bearer " para quedarnos solo con el código
        if(StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}