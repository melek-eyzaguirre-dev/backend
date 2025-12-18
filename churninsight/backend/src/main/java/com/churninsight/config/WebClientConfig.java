package com.churninsight.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuración de WebClient para llamadas HTTP al ML Service
 * 
 * WebClient es la forma moderna de hacer llamadas HTTP en Spring
 * (mejor que RestTemplate para aplicaciones reactivas)
 * 
 * Se configura aquí como un Bean para reutilizar en toda la aplicación
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Configuration
public class WebClientConfig {

    /**
     * Crea un Bean de WebClient para comunicarse con el ML Service
     * 
     * El ML Service corre en: http://localhost:8000
     * 
     * @return WebClient configurado y listo para usar
     */
    @Bean
    public WebClient webClient() {
        return WebClient.builder()
            .baseUrl("http://localhost:8000")
            .build();
    }
}
