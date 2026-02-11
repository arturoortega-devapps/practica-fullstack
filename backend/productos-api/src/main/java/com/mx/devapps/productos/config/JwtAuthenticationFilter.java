package com.mx.devapps.productos.config;

import com.mx.devapps.productos.service.CustomUserDetailsService;
import com.mx.devapps.productos.utils.JwtUtil;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService customUserDetailsService;

    public JwtAuthenticationFilter(JwtUtil jwtUtil, CustomUserDetailsService customUserDetailsService) {
        this.jwtUtil = jwtUtil;
        this.customUserDetailsService = customUserDetailsService;
        //this.userDetailsService = userDetailsService;
    }

    private static final Logger LOG = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        try {
            String authorizationHeader = request.getHeader("Authorization");
            String token = null;
            String username = null;

            if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
                LOG.error("No token found");
                filterChain.doFilter(request, response); //continua con el sig filtro
                return;
            }
            token = authorizationHeader.substring(7);
            LOG.info("Token: {}", token);
            username = jwtUtil.extractUsername(token);

            if (username == null ||
                    SecurityContextHolder.getContext().getAuthentication() != null) {
                LOG.error("Invalid token or user already authenticated");
                filterChain.doFilter(request, response); //continua con el sig filtro
                return;
            }
            UserDetails userDetails =
                    customUserDetailsService.loadUserByUsername(username); //carga el usuario desde la bd

            if (jwtUtil.isTokenValid(token, userDetails)) {

                //manera para autenticarnos
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities() //obtiene os roles
                        );

                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request)
                );

                // donde estabatodo el contexto de nuestras conexiones
                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);
            }
        } catch (JwtException e) {
            LOG.error("Error al procesar el token: {}",e.getMessage());
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.getWriter().write("Token JWT invalido: " + e.getMessage());
            return;
        }
        filterChain.doFilter(request, response);
    }
}
