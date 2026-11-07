package com.mj.spring.boot.core.autoconfigure;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import tools.jackson.databind.json.JsonMapper;

class JacksonAutoConfigurationTest {

    private final JacksonAutoConfiguration configuration = new JacksonAutoConfiguration();

    @Test
    void lowercasesIncomingStringValues() {
        JsonMapperBuilderCustomizer customizer = configuration.lowercaseStringValuesCustomizer();
        var builder = JsonMapper.builder();
        customizer.customize(builder);
        var mapper = builder.build();

        assertThat(mapper.readValue("\"  HeLLo WoRLD  \"", String.class)).isEqualTo("hello world");
    }
}
