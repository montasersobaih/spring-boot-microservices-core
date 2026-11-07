package com.mj.spring.boot.core.exception.handler;

import com.mj.spring.boot.core.support.TestFixtures;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.Set;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;

import static org.assertj.core.api.Assertions.assertThat;

@SuppressWarnings("unchecked")
class ValidationExceptionHandlerTest {

    private final ValidationExceptionHandler handler = new ValidationExceptionHandler(TestFixtures.messageSource());

    private ConstraintViolation<Object> violation = Mockito.mock(ConstraintViolation.class);

    @AfterEach
    void resetLocale() {
        LocaleContextHolder.resetLocaleContext();
    }

    @Test
    void returnsEmptyReasonsWhenThereAreNoViolations() {
        var response = handler.handleConstraintViolation(new ConstraintViolationException(Set.of()));

        assertThat(response.error().code()).isEqualTo(HttpStatus.BAD_REQUEST.value());
        assertThat(response.error().reasons()).isEmpty();
    }

    @Test
    void translatesConstraintViolationMessages() {
        Mockito.when(violation.getMessage()).thenReturn("message.exception.system.unknown");

        var response = handler.handleConstraintViolation(new ConstraintViolationException(Set.of(violation)));

        assertThat(response.success()).isFalse();
        assertThat(response.error().code()).isEqualTo(HttpStatus.BAD_REQUEST.value());
        assertThat(response.error().reasons())
                .containsExactly("An unexpected error occurred. Please contact support if the problem persists.");
    }

    @Test
    void keepsUnknownMessageCodes() {
        Mockito.when(violation.getMessage()).thenReturn("validation.custom.code");
        var response = handler.handleConstraintViolation(new ConstraintViolationException(Set.of(violation)));
        assertThat(response.error().reasons()).containsExactly("validation.custom.code");
    }

    @Test
    void translatesUsingCurrentLocale() {
        LocaleContextHolder.setLocale(java.util.Locale.forLanguageTag("ar"));
        Mockito.when(violation.getMessage()).thenReturn("message.exception.system.unknown");

        var response = handler.handleConstraintViolation(new ConstraintViolationException(Set.of(violation)));

        assertThat(response.error().reasons())
                .containsExactly("حدث خطأ غير متوقع. يُرجى التواصل مع الدعم الفني إذا استمرت المشكلة.");
    }
}
