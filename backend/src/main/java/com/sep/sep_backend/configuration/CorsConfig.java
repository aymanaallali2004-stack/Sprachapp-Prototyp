package com.sep.sep_backend.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Globale CORS Konfiguration.
 *
 * <p>Damit funktionieren alle /api/** Endpoints über das Angular Frontend (localhost:4200),
 * ohne dass man überall @CrossOrigin setzen muss. Das hat nichts mit Auth zu tun,
 * dein Token bleibt weiterhin notwendig.</p>
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                // wichtig: nicht "*" verwenden, sondern exakt die Frontend-Origin
                .allowedOrigins("http://localhost:4200")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // wir erlauben alle Header, damit X-Auth-Token + multipart sauber gehen
                .allowedHeaders("*")
                // wenn du Cookies/Sessions nutzen würdest, dann true setzen:
                // .allowCredentials(true)
                .maxAge(3600);
    }
}
