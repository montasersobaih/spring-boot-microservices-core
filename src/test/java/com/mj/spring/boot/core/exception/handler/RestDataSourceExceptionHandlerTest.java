package com.mj.spring.boot.core.exception.handler;

import static org.assertj.core.api.Assertions.assertThat;

import com.mj.spring.boot.core.exception.handler.web.RestDataSourceExceptionHandler;
import com.mj.spring.boot.core.support.TestFixtures;
import java.sql.SQLException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;

class RestDataSourceExceptionHandlerTest {

    private final RestDataSourceExceptionHandler handler = new RestDataSourceExceptionHandler(TestFixtures.messageSource());

    @AfterEach
    void resetLocale() {
        LocaleContextHolder.resetLocaleContext();
    }

    @Test
    void handlesDataIntegrityViolationAsUnknownServerError() {
        var exception = new DataIntegrityViolationException(
                "could not execute statement", new SQLException("Duplicate entry 'value' for key 'uk'"));

        var response = handler.handle(exception);

        assertThat(response.success()).isFalse();
        assertThat(response.error().code()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
        assertThat(response.error().reasons())
                .containsExactly("An unhandled error occurred. Please contact support if the problem persists.");
    }

    @Test
    void handlesDataIntegrityViolationWithoutCause() {
        var response = handler.handle(new DataIntegrityViolationException("Duplicate entry 'value'"));
        assertThat(response.error().code()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
    }
}
