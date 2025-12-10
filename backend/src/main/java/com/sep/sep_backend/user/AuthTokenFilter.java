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
        return !path.startsWith("/api/");
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String tokenValue = request.getHeader("X-Auth-Token");

        Optional<AuthToken> tokenOpt = tokenService.verify(tokenValue);
        if (tokenOpt.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setCharacterEncoding(StandardCharsets.UTF_8.name());
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\"message\":\"Ungültige oder abgelaufene Sitzung. Bitte erneut anmelden.\"}"
            );
            return;
        }

        AuthToken token = tokenOpt.get();
        // User-ID ins Request-Attribut hängen, damit Controller sie verwenden können
        request.setAttribute("authUserId", token.getUserId());

        filterChain.doFilter(request, response);
    }
}
