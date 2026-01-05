package com.example.demo;
 // <--- CONTROLLA CHE QUESTO SIA UGUALE AGLI ALTRI TUOI FILE

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Questo comando dice al sito:
        // "Se l'indirizzo inizia con /uploads/, vai a cercare i file nella cartella uploads del mio Mac"
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");
    }
}
