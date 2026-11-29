package com.mj.spring.boot.core.exception.handler;

import com.mj.spring.boot.core.exception.handler.web.RestBaseExceptionHandler;
import com.mj.spring.boot.core.exception.handler.web.RestControllerExceptionHandler;
import com.mj.spring.boot.core.exception.technical.TechnicalException;
import com.mj.spring.boot.core.support.TestFixtures;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import tools.jackson.core.JacksonException;
import tools.jackson.core.exc.StreamReadException;
import tools.jackson.databind.exc.InvalidFormatException;

import static org.assertj.core.api.Assertions.assertThat;

class RestBaseExceptionHandlerTest {

    private static final String UNKNOWN_MESSAGE =
            "An unhandled error occurred. Please contact support if the problem persists.";

    private final RestBaseExceptionHandler handler = new RestControllerExceptionHandler(TestFixtures.messageSource());

    @AfterEach
    void resetLocale() {
        LocaleContextHolder.resetLocaleContext();
    }

    @Test
    void returnsWrappedApplicationExceptionWhenJacksonCauseIsApplicationException() {
        var jacksonException = Mockito.mock(JacksonException.class);
        Mockito.when(jacksonException.getCause())
                .thenReturn(new TechnicalException("unhandled", HttpStatus.CONFLICT));

        var response = handler.handle(jacksonException);

        assertThat(response.success()).isFalse();
        assertThat(response.error().code()).isEqualTo(HttpStatus.CONFLICT.value());
        assertThat(response.error().reasons()).containsExactly(UNKNOWN_MESSAGE);
    }

    @Test
    void returnsInternalServerErrorForInvalidFormatException() {
        var response = handler.handle(Mockito.mock(InvalidFormatException.class));

        assertThat(response.error().code()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
        assertThat(response.error().reasons()).containsExactly(UNKNOWN_MESSAGE);
    }

    @Test
    void returnsInternalServerErrorForStreamReadException() {
        var response = handler.handle(Mockito.mock(StreamReadException.class));

        assertThat(response.error().code()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
        assertThat(response.error().reasons()).containsExactly(UNKNOWN_MESSAGE);
    }

    @Test
    void returnsInternalServerErrorForUnrecognizedJacksonException() {
        var response = handler.handle(Mockito.mock(JacksonException.class));

        assertThat(response.error().code()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
        assertThat(response.error().reasons()).containsExactly(UNKNOWN_MESSAGE);
    }

    @Test
    void translatesMessageUsingCurrentLocale() {
        LocaleContextHolder.setLocale(java.util.Locale.forLanguageTag("ar"));

        var response = handler.handle(Mockito.mock(JacksonException.class));

        assertThat(response.error().reasons())
                .containsExactly("حدث خطأ غير متوقع. يُرجى التواصل مع الدعم الفني إذا استمرت المشكلة.");
    }
}
