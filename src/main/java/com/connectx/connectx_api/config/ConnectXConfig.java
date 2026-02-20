package com.connectx.connectx_api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ConnectXConfig implements WebMvcConfigurer {

    public void addCorsMappings(CorsRegistry registry) {
        // Permitir todas as origens (ou você pode especificar um domínio específico)
        registry.addMapping("/api/**") // Define o caminho das suas APIs
                .allowedOrigins("http://localhost:4200") // Substitua pelo URL do seu front-end
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Métodos permitidos
                .allowedHeaders("*") // Permite todos os cabeçalhos
                .allowCredentials(true); // Permite credenciais (se necessário)
    }

}
