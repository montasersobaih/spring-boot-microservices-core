package com.mj.spring.boot.core.exception.handler;

import static org.assertj.core.api.Assertions.assertThat;

import com.mj.spring.boot.core.exception.handler.web.RestSecurityExceptionHandler;
import com.mj.spring.boot.core.support.TestFixtures;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;

class RestSecurityExceptionHandlerTest {

    private final RestSecurityExceptionHandler handler = new RestSecurityExceptionHandler(TestFixtures.messageSource());

    @AfterEach
    void resetLocale() {
        LocaleContextHolder.resetLocaleContext();
    }

    @Test
    void handlesAccessDeniedAsForbidden() {
        var response = handler.handle(new AccessDeniedException("Access is denied"));

        assertThat(response.success()).isFalse();
        assertThat(response.error().code()).isEqualTo(HttpStatus.FORBIDDEN.value());
        assertThat(response.error().status()).isEqualTo("Forbidden");
        assertThat(response.error().reasons())
                .containsExactly("An unhandled error occurred. Please contact support if the problem persists.");
    }
}
