package com.mj.spring.boot.core.constant;

import com.mj.spring.boot.core.exception.UnSupportedLanguage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.http.HttpStatus;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SupportedLanguageTest {

    @ParameterizedTest
    @ValueSource(strings = {"en", "AR", "Fr", "dE", "eS"})
    void resolvesLanguageCodesCaseInsensitively(String language) {
        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> SupportedLanguage.from(language));
    }

    @Test
    void caseInSensitiveLanguageCodeShouldEquals() {
        assertThat(SupportedLanguage.from("en")).isEqualTo(SupportedLanguage.EN);
        assertThat(SupportedLanguage.from("AR")).isEqualTo(SupportedLanguage.AR);
        assertThat(SupportedLanguage.from("Fr")).isEqualTo(SupportedLanguage.FR);
        assertThat(SupportedLanguage.from("dE")).isEqualTo(SupportedLanguage.DE);
        assertThat(SupportedLanguage.from("eS")).isEqualTo(SupportedLanguage.ES);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"it"})
    void rejectsMissingOrNullLanguage(String language) {
        assertThatThrownBy(() -> SupportedLanguage.from(language))
                .isInstanceOf(UnSupportedLanguage.class)
                .hasMessage("message.exception.system.i18n.unsupported-language")
                .satisfies(exception -> assertThat(((UnSupportedLanguage) exception).getHttpStatus())
                        .isEqualTo(HttpStatus.NOT_ACCEPTABLE));
    }
}
