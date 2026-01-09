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

        // Wichtig: Preflight Requests (OPTIONS) dürfen NIE geblockt werden, sonst kommt CORS Fehler im Browser
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // /api/auth/** bleibt öffentlich (Login, Register, Username-Check)
        if (path.startsWith("/api/auth")) {
            return true;
        }

        // alles außerhalb von /api/** ist ebenfalls öffentlich
        return !path.startsWith("/api/");
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        // Kleiner CORS-Schutz: falls wir hier früh (401) abbrechen, braucht der Browser trotzdem CORS Header
        addCorsHeadersIfNeeded(request, response);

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
                    "{\"message\":\"Ungültige oder abgelaufene Sitzung. Bitte erneut anmelden.\"}"
            );
            return;
        }

        AuthToken token = tokenOpt.get();
        // User-ID ins Request packen, falls Controller sie später brauchen
        request.setAttribute("authUserId", token.getUser().getId());

        filterChain.doFilter(request, response);
    }

    /**
     * Fügt CORS Header hinzu, damit der Browser Antworten (auch Fehler) akzeptiert.
     *
     * <p>Wir erlauben hier lokal Angular auf http://localhost:4200.</p>
     */
    private void addCorsHeadersIfNeeded(HttpServletRequest request, HttpServletResponse response) {
        String origin = request.getHeader("Origin");
        if (origin == null) {
            return;
        }

        // Nur unsere Frontend-Origin erlauben (best practice, nicht "*")
        if ("http://localhost:4200".equals(origin)) {
            response.setHeader("Access-Control-Allow-Origin", origin);
            response.setHeader("Vary", "Origin");

            // Erlaubte Methoden + Header (wichtig wegen X-Auth-Token + multipart)
            response.setHeader("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
            response.setHeader("Access-Control-Allow-Headers", "X-Auth-Token,Content-Type");
            response.setHeader("Access-Control-Max-Age", "3600");
        }
    }
}
