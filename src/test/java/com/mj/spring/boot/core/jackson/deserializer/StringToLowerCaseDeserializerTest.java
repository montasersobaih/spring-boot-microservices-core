package com.mj.spring.boot.core.jackson.deserializer;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;

import static org.assertj.core.api.Assertions.assertThat;

class StringToLowerCaseDeserializerTest {

    private final JsonMapper mapper = JsonMapper.builder()
            .addModule(new SimpleModule("test-module") {{
                addDeserializer(String.class, new StringToLowerCaseDeserializer());
            }})
            .build();

    @Test
    void trimsAndLowercasesTextValues() {
        assertThat(mapper.readValue("\"  HeLLo WoRLD  \"", String.class)).isEqualTo("hello world");
        assertThat(mapper.readValue("\"  HeLLo_WoRLD  \"", String.class)).isEqualTo("hello_world");
    }

    @Test
    void keepsEmptyTextValuesEmpty() {
        assertThat(mapper.readValue("\"\"", String.class)).isEmpty();
    }

    @Test
    void returnsNullForNonTextValues() {
        assertThat(mapper.readValue("123", String.class)).isNull();
        assertThat(mapper.readValue("true", String.class)).isNull();
        assertThat(mapper.readValue("null", String.class)).isNull();
    }
}
