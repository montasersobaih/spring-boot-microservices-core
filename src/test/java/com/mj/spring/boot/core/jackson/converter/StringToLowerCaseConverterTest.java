package com.mj.spring.boot.core.jackson.converter;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StringToLowerCaseConverterTest {

    private final StringToLowerCaseConverter converter = new StringToLowerCaseConverter();

    @Test
    void lowercasesValue() {
        assertThat(converter.convert("HeLLo WoRLD")).isEqualTo("hello world");
        assertThat(converter.convert("HeLLo_WoRLD")).isEqualTo("hello_world");
    }

    @Test
    void keepsNullAsNull() {
        assertThat(converter.convert(null)).isNull();
    }
}
