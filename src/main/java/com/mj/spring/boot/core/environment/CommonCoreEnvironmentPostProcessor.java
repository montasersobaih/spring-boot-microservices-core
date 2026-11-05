package com.mj.spring.boot.core.environment;

import java.io.IOException;
import org.springframework.boot.EnvironmentPostProcessor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 04-11-2026
 * @since 1.0.0
 */

public final class CommonCoreEnvironmentPostProcessor implements EnvironmentPostProcessor {

    private static final String RESOURCE_NAME = "common-core.yml";

    private static final String PROPERTY_SOURCE_NAME = "common-core";

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        try {
            Resource resource = new ClassPathResource(RESOURCE_NAME);
            var propertySources = new YamlPropertySourceLoader().load(PROPERTY_SOURCE_NAME, resource);
            propertySources.forEach(environment.getPropertySources()::addLast);
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to load " + RESOURCE_NAME, ex);
        }
    }
}