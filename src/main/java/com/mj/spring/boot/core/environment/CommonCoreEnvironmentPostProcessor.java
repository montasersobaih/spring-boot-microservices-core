package com.mj.spring.boot.core.environment;

import java.io.IOException;
import org.springframework.boot.EnvironmentPostProcessor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public final class CommonCoreEnvironmentPostProcessor implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        try {
            YamlPropertySourceLoader loader = new YamlPropertySourceLoader();
            Resource resource = new ClassPathResource("application.yml");
            PropertySource<?> propertySource = loader.load("application", resource).get(0);
            environment.getPropertySources().addLast(propertySource);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load application.yml", e);
        }
    }
}