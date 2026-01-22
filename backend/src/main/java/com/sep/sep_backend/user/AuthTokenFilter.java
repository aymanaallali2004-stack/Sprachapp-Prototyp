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

/**
 * Filter zur Token-Prüfung für geschützte API-Endpunkte.
 *
 * <p>Liest das Token aus dem Header "X-Auth-Token" und validiert es über den TokenService.
 * Öffentliche Pfade (z.B. /api/auth/**) werden nicht gefiltert.</p>
 */
@Component
public class AuthTokenFilter extends OncePerRequestFilter {

    private final TokenService tokenService;

    /**
     * Erstellt den Filter mit dem benötigten TokenService.
     *
     * @param tokenService Service zum Prüfen/Validieren von Tokens
     */
    public AuthTokenFilter(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    /**
     * Entscheidet, ob für die aktuelle Anfrage KEIN Filter ausgeführt werden soll.
     *
     * <p>OPTIONS (CORS Preflight) wird immer durchgelassen.
     * Außerdem bleiben /api/auth/** sowie alles außerhalb von /api/** öffentlich.</p>
     *
     * @param request HTTP Request
     * @return true, wenn nicht gefiltert werden soll
     */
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

    /**
     * Führt die Token-Prüfung durch und blockt bei ungültigem/fehlendem Token mit 401.
     *
     * <p>Bei gültigem Token wird die User-ID als Request-Attribut "authUserId" abgelegt,
     * damit Controller diese Information später nutzen können.</p>
     *
     * @param request HTTP Request
     * @param response HTTP Response
     * @param filterChain Filter-Kette
     * @throws ServletException Servlet-Fehler
     * @throws IOException I/O-Fehler
     */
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
     * Fügt (wenn nötig) CORS-Header zur Response hinzu, damit der Browser die Antwort akzeptiert
     * (auch bei Fehlern wie 401).
     *
     * @param request HTTP Request (liefert z.B. Origin-Header)
     * @param response HTTP Response (Header werden gesetzt)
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
