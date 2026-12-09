package com.falcon.jobportal.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    private final RememberMeInterceptor rememberMeInterceptor;
    private final String uploadDir;

    public WebMvcConfig(RememberMeInterceptor rememberMeInterceptor,
                        @Value("${app.upload.dir:./uploads}") String uploadDir) {
        this.rememberMeInterceptor = rememberMeInterceptor;
        this.uploadDir = uploadDir;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // remember-me auto-login disabled: an email cookie alone must never log anyone in
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path imagesPath = Paths.get(uploadDir).toAbsolutePath().normalize().resolve("images");
        String fileLocation = imagesPath.toUri().toString();
        if (!fileLocation.endsWith("/")) {
            fileLocation += "/";
        }
        registry.addResourceHandler("/images/**")
                .addResourceLocations(fileLocation, "classpath:/static/images/");
    }
}
