package com.mj.spring.boot.core.jackson.converter;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StringToUpperCaseConverterTest {

    private final StringToUpperCaseConverter converter = new StringToUpperCaseConverter();

    @Test
    void uppercasesValue() {
        assertThat(converter.convert("HeLLo WoRLD")).isEqualTo("HELLO WORLD");
        assertThat(converter.convert("HeLLo_WoRLD")).isEqualTo("HELLO_WORLD");
    }

    @Test
    void keepsNullAsNull() {
        assertThat(converter.convert(null)).isNull();
    }
}
