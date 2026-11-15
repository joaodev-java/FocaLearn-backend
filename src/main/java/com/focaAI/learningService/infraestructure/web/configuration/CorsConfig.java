package com.focaAI.learningService.infraestructure.web.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Value("${api.cors.origins")
    private String[] origens;
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/assistant/**").
                allowedOriginPatterns(origens)
                .allowedMethods("POST", "GET", "OPTIONS")
                .allowedHeaders("*").allowCredentials(true);
    }
}