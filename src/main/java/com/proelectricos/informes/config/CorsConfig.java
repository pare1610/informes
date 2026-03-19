package com.proelectricos.informes.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
/**
 * Configuracion global de CORS (Cross-Origin Resource Sharing).
 * <p>
 * Permite que el frontend Angular (por defecto en {@code http://localhost:4200})
 * pueda consumir los endpoints {@code /api/**} de este backend sin que el
 * navegador bloquee las peticiones por politica de mismo origen.
 * <p>
 * Los origenes permitidos se leen de la propiedad
 * {@code app.cors.allowed-origins} en {@code application.properties}.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    /** Origenes permitidos; se inyectan desde application.properties. */
    @Value("${app.cors.allowed-origins:http://localhost:4200}")
    private String[] allowedOrigins;
    /**
     * Registra las reglas CORS para todas las rutas que empiecen por /api/.
     * <ul>
     *   <li>Metodos permitidos: GET, POST, PUT, DELETE, OPTIONS</li>
     *   <li>Headers: todos (*)</li>
     *   <li>Credenciales (cookies/auth): habilitadas</li>
     * </ul>
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}