package com.mj.spring.boot.core.exception.handler;

import com.mj.spring.boot.core.exception.handler.web.RestValidationExceptionHandler;
import com.mj.spring.boot.core.support.TestFixtures;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.Set;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;

import static org.assertj.core.api.Assertions.assertThat;

@SuppressWarnings("unchecked")
class RestValidationExceptionHandlerTest {

    private final RestValidationExceptionHandler handler = new RestValidationExceptionHandler(TestFixtures.messageSource());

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
        Mockito.when(violation.getMessage()).thenReturn("exception.technical.unhandled");

        var response = handler.handleConstraintViolation(new ConstraintViolationException(Set.of(violation)));

        assertThat(response.success()).isFalse();
        assertThat(response.error().code()).isEqualTo(HttpStatus.BAD_REQUEST.value());
        assertThat(response.error().reasons())
                .containsExactly("An unhandled error occurred. Please contact support if the problem persists.");
    }

    @Test
    void keepsUnknownMessageCodes() {
        Mockito.when(violation.getMessage()).thenReturn("validation.custom.code");
        var response = handler.handleConstraintViolation(new ConstraintViolationException(Set.of(violation)));
        assertThat(response.error().reasons()).containsExactly("message.validation.custom.code");
    }

    @Test
    void translatesUsingCurrentLocale() {
        LocaleContextHolder.setLocale(java.util.Locale.forLanguageTag("ar"));
        Mockito.when(violation.getMessage()).thenReturn("exception.technical.unhandled");

        var response = handler.handleConstraintViolation(new ConstraintViolationException(Set.of(violation)));

        assertThat(response.error().reasons())
                .containsExactly("حدث خطأ غير متوقع. يُرجى التواصل مع الدعم الفني إذا استمرت المشكلة.");
    }
}
