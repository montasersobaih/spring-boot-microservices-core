package com.mj.spring.boot.core.utilities;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class StringUtilsTest {

    @Test
    void convertsCaseUsingRootLocale() {
        assertThat(StringUtils.toLowerCase("HeLLo")).isEqualTo("hello");
        assertThat(StringUtils.toUpperCase("HeLLo")).isEqualTo("HELLO");
    }

    @Test
    void capitalizesFirstCharacterOnly() {
        assertThat(StringUtils.capitalize("hello")).isEqualTo("Hello");
        assertThat(StringUtils.deCapitalize("Hello")).isEqualTo("hello");
        assertThat(StringUtils.deCapitalize("URL")).isEqualTo("uRL");
    }

    @Test
    void returnsNullOrEmptyInputUnchanged() {
        assertThat(StringUtils.capitalize(null)).isNull();
        assertThat(StringUtils.deCapitalize(null)).isNull();
        assertThat(StringUtils.capitalize("")).isEmpty();
        assertThat(StringUtils.deCapitalize("")).isEmpty();
    }

    @Test
    void treatsNullAndEmptyAsNullOrEmpty() {
        assertThat(StringUtils.isNullOrEmpty(null)).isTrue();
        assertThat(StringUtils.isNullOrEmpty("")).isTrue();
        assertThat(StringUtils.isNullOrEmpty(" ")).isFalse();
    }

    @Test
    void detectsNonEmptyValues() {
        assertThat(StringUtils.isNotEmpty("value")).isTrue();
        assertThat(StringUtils.isNotEmpty(" ")).isTrue();
        assertThat(StringUtils.isNotEmpty("")).isFalse();
    }

    @Test
    void detectsNonBlankValues() {
        assertThat(StringUtils.isNotBlank("value")).isTrue();
        assertThat(StringUtils.isNotBlank(" ")).isFalse();
        assertThat(StringUtils.isNotBlank("")).isFalse();
    }

    @Test
    void treatsNullEmptyAndWhitespaceAsNullOrBlank() {
        assertThat(StringUtils.isNullOrBlank(null)).isTrue();
        assertThat(StringUtils.isNullOrBlank("")).isTrue();
        assertThat(StringUtils.isNullOrBlank(" \t\n")).isTrue();
        assertThat(StringUtils.isNullOrBlank("value")).isFalse();
        assertThat(StringUtils.isNullOrBlank(" value ")).isFalse();
    }

    @Test
    void isNotBlankAndIsNotEmptyRejectNull() {
        assertThatThrownBy(() -> StringUtils.isNotBlank(null))
                .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> StringUtils.isNotEmpty(null))
                .isInstanceOf(NullPointerException.class);
    }
}
