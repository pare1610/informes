package com.proelectricos.informes;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
/**
 * Clase principal de la aplicacion Spring Boot.
 * <p>
 * {@code @SpringBootApplication} habilita:
 * <ul>
 *   <li>Auto-configuracion de Spring Boot (datasource, JPA, web, etc.)</li>
 *   <li>Escaneo de componentes desde este paquete hacia abajo
 *       (controllers, services, repositories, configs).</li>
 * </ul>
 * Al ejecutar {@code main}, se levanta un servidor Tomcat embebido en el puerto 8080.
 */
@SpringBootApplication
public class InformesApplication {
    public static void main(String[] args) {
        SpringApplication.run(InformesApplication.class, args);
    }
}