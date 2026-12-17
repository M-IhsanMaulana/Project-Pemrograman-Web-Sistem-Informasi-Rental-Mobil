package com.rentalmobil.frontend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

/**
 * Konfigurasi RestTemplate untuk frontend.
 *
 * RestTemplate inilah yang dipakai frontend controller untuk memanggil
 * REST API backend (GET, POST, PUT, DELETE), bukan JavaScript Fetch API.
 *
 * rootUri diarahkan ke http://localhost:<server.port> sehingga pemanggilan
 * cukup memakai path relatif seperti "/api/mobil".
 */
@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder,
                                     @Value("${server.port:8080}") int port) {
        return builder
                .rootUri("http://localhost:" + port)
                .connectTimeout(Duration.ofSeconds(5))
                .readTimeout(Duration.ofSeconds(15))
                .build();
    }
}
