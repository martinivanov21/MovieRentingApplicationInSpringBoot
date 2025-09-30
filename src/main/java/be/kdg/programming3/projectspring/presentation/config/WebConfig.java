package be.kdg.programming3.projectspring.presentation.config;

import be.kdg.programming3.projectspring.presentation.converter.GenreAttributeConverter;
import be.kdg.programming3.projectspring.presentation.converter.GenreConverter;
import jakarta.servlet.http.HttpSession;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(new GenreConverter());
    }

}
