package com.mj.spring.boot.core.environment;

import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.StandardEnvironment;

import static org.assertj.core.api.Assertions.assertThat;

class EnvironmentPostProcessorTest {

    private static final String PROPERTY_SOURCE_NAME = "common-core";

    private StandardEnvironment environment;

    @BeforeEach
    void setup() {
        environment = new StandardEnvironment();
    }

    @Test
    void loadsCommonCoreConfigurationFromClasspath() {
        new EnvironmentPostProcessor().postProcessEnvironment(environment, null);

        assertThat(environment.getPropertySources().contains(PROPERTY_SOURCE_NAME)).isTrue();
        assertThat(environment.getProperty("spring.messages.encoding")).isEqualTo("UTF-8");
        assertThat(environment.getProperty("spring.messages.basename[0]")).isEqualTo("default-messages");
        assertThat(environment.getProperty("spring.messages.basename[1]")).isEqualTo("messages");
        assertThat(environment.getProperty("spring.jackson.property-naming-strategy")).isEqualTo("SNAKE_CASE");
    }

    @Test
    void addsConfigurationAtLowestPrecedence() {
        environment.getPropertySources().addFirst(
                new MapPropertySource("override", Map.of("spring.messages.encoding", "OVERRIDE")));

        new EnvironmentPostProcessor().postProcessEnvironment(environment, null);

        assertThat(environment.getProperty("spring.messages.encoding")).isEqualTo("OVERRIDE");
        assertThat(environment.getPropertySources().get(PROPERTY_SOURCE_NAME)).isNotNull();
    }
}
