package com.mj.spring.boot.core.autoconfigure;

import java.util.Locale;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.context.MessageSource;

import static org.assertj.core.api.Assertions.assertThat;

@SuppressWarnings("removal")
class MessageSourceAutoConfigurationTest {

    private static final Locale DEFAULT_LANGUAGE = Locale.ENGLISH;

    private static MessageSource messageSource;

    @BeforeAll
    static void setup() {
        messageSource = new MessageSourceAutoConfiguration().messageSource();
    }

    @AfterAll
    static void shutdown() {
        messageSource = null;
    }

    @Test
    void loadsDefaultMessagesForEnglish() {
        var messageKey = "message.exception.technical.unhandled";
        var translation = "An unhandled error occurred. Please contact support if the problem persists.";

        assertThat(messageSource.getMessage(messageKey, null, DEFAULT_LANGUAGE)).isEqualTo(translation);
    }

    @Test
    void loadsArabicMessages() {
        var language = Locale.forLanguageTag("ar");
        var messageKey = "message.exception.technical.i18n.unsupported-language";
        var translation = "اللغة غير مدعومة.";

        assertThat(messageSource.getMessage(messageKey, null, language)).isEqualTo(translation);
    }

    @Test
    void fallsBackToMessageCodeForUnknownKeys() {
        var language = Locale.ENGLISH;
        var messageKey = "unknown.message.code";
        var translation = "unknown.message.code";

        assertThat(messageSource.getMessage(messageKey, null, DEFAULT_LANGUAGE)).isEqualTo(translation);
    }
}
