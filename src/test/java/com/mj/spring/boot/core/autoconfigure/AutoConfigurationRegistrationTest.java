package com.mj.spring.boot.core.autoconfigure;

import com.mj.spring.boot.core.context.ApplicationContextInitializer;
import com.mj.spring.boot.core.environment.EnvironmentPostProcessor;
import com.mj.spring.boot.core.utilities.StringUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Properties;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class AutoConfigurationRegistrationTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports"
    })
    void registersEveryAutoConfiguration(String autoConfigurationFile) throws IOException {
        var registered = Collections.<String>emptyList();

        try (var stream = getClass().getClassLoader().getResourceAsStream(autoConfigurationFile)) {
            assertThat(stream).isNotNull();
            registered = new String(stream.readAllBytes(), StandardCharsets.UTF_8)
                    .lines()
                    .filter(StringUtils::isNotBlank)
                    .toList();
        }

        assertThat(registered).containsExactlyInAnyOrderElementsOf(List.of(
                CQRSAutoConfiguration.class.getName(),
                ExceptionHandlingAutoConfiguration.class.getName(),
                I18nAutoConfiguration.class.getName(),
                JacksonAutoConfiguration.class.getName()
        ));
    }

    @ParameterizedTest
    @ValueSource(strings = "META-INF/spring.factories")
    void registersContextInitializerAndEnvironmentPostProcessor(String factories) throws IOException {
        var properties = new Properties();
        try (var stream = getClass().getClassLoader().getResourceAsStream(factories)) {
            assertThat(stream).isNotNull();
            properties.load(stream);
        }

        assertThat(properties.getProperty("org.springframework.context.ApplicationContextInitializer"))
                .isEqualTo(ApplicationContextInitializer.class.getName());
        assertThat(properties.getProperty("org.springframework.boot.EnvironmentPostProcessor"))
                .isEqualTo(EnvironmentPostProcessor.class.getName());
    }
}
