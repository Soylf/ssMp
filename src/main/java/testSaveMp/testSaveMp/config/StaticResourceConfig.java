package testSaveMp.testSaveMp.config;

import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class StaticResourceConfig implements WebMvcConfigurer {
    @Value("${item.absolute-path}")
    private String absolutePath;

    @Override
    public void addResourceHandlers(@NotNull ResourceHandlerRegistry registry) {
        Path dir = Paths.get(absolutePath).toAbsolutePath().normalize();
        registry.addResourceHandler("/files/**")
                .addResourceLocations(dir.toUri().toString());
    }
}