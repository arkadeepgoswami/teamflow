package com.teamflow.teamflow_api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
     public void addCorsMappings(CorsRegistry registry) {
          registry.addMapping("/api/**")                 //	Apply CORS to API endpoints
                .allowedOrigins("http://localhost:4200") // Which origins are permitted
                .allowedMethods(                         // Which HTTP methods are permitted
                    "GET",
                    "POST",
                    "PUT",
                    "PATCH",
                    "DELETE",
                    "OPTIONS"
                )
                .allowedHeaders("*");                    // Allow any request header
     }


}
