package com.mj.spring.boot.core.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BaseExceptionTest {

    @Test
    void defaultsToUnhandledMessageAndInternalServerError() {
        var exception = new BaseException("") {};

        assertThat(exception.getMessage()).isEqualTo("exception.");
        assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Test
    void acceptsCustomMessageAndDefaultsToInternalServerError() {
        var exception = new BaseException("technical.unhandled") {};

        assertThat(exception.getMessage()).isEqualTo("exception.technical.unhandled");
        assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Test
    void carriesCustomStatus() {
        var exception = new BaseException("technical.unhandled", HttpStatus.CONFLICT) {};
        assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.CONFLICT);
    }

    @Test
    void carriesCauseWithDefaultInternalServerErrorStatus() {
        var cause = new IllegalStateException("boom");
        var exception = new BaseException("operation.failed", cause) {};

        assertThat(exception.getMessage()).isEqualTo("exception.operation.failed");
        assertThat(exception.getCause()).isSameAs(cause);
        assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Test
    void carriesCauseWithCustomStatus() {
        var cause = new IllegalStateException("boom");
        var exception = new BaseException("operation.failed", cause, HttpStatus.CONFLICT) {};

        assertThat(exception.getMessage()).isEqualTo("exception.operation.failed");
        assertThat(exception.getCause()).isSameAs(cause);
        assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.CONFLICT);
    }

    @Test
    void rejectsNullMessageAndStatus() {
        assertThatThrownBy(() -> new BaseException(null) {})
                .isInstanceOf(NullPointerException.class)
                .hasMessage("message must not be null");
        assertThatThrownBy(() -> new BaseException("message", (HttpStatus) null) {})
                .isInstanceOf(NullPointerException.class)
                .hasMessage("httpStatus must not be null");
    }
}
