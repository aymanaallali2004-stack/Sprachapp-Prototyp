package com.sep.sep_backend.user;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

// Filter, der bei geschützten Endpoints das Token prüft
@Component
public class AuthTokenFilter extends OncePerRequestFilter {

    private final TokenService tokenService;

    public AuthTokenFilter(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();

        // /api/auth/** bleibt öffentlich (Login, Register, Username-Check)
        if (path.startsWith("/api/auth")) {
            return true;
        }

        // alles außerhalb von /api/** ist ebenfalls öffentlich
        if (!path.startsWith("/api/")) {
            return true;
        }

        // OPTIONS-Requests (Preflight) immer durchlassen
        return "OPTIONS".equalsIgnoreCase(request.getMethod());
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        // Token kommt vom Frontend als Header
        String tokenValue = request.getHeader("X-Auth-Token");
        System.out.println("AuthTokenFilter input: " + tokenValue);

        Optional<AuthToken> tokenOpt = tokenService.verify(tokenValue);
        if (tokenOpt.isEmpty()) {
            // kein oder ungültiges Token → 401 zurückgeben
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setCharacterEncoding(StandardCharsets.UTF_8.name());
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\"message\":\"Ungültige oder abgelaufene Sitzung. Bitte erneut anmelden.\"}");
            return;
        }

        AuthToken token = tokenOpt.get();
        // User-ID ins Request packen, falls Controller sie später brauchen
        request.setAttribute("authUserId", token.getUser().getId());

        filterChain.doFilter(request, response);
    }
}
