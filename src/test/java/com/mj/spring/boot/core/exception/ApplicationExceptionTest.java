package com.mj.spring.boot.core.exception;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class ApplicationExceptionTest {

    @Test
    void defaultsToUnknownMessageAndInternalServerError() {
        var exception = new ApplicationException();

        assertThat(exception.getMessage()).isEqualTo("message.exception.technical.unknown");
        assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Test
    void acceptsCustomMessageAndDefaultsToInternalServerError() {
        var exception = new ApplicationException("message.exception.data.duplicate-value");

        assertThat(exception.getMessage()).isEqualTo("message.exception.data.duplicate-value");
        assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Test
    void carriesCustomStatus() {
        var exception = new ApplicationException("message.exception.data.duplicate-value", HttpStatus.CONFLICT);

        assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.CONFLICT);
    }

    @Test
    void rejectsNullMessageAndStatus() {
        assertThatThrownBy(() -> new ApplicationException(null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("message must not be null");
        assertThatThrownBy(() -> new ApplicationException("message", null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("httpStatus must not be null");
    }

    @Test
    void cqrsHandlerNotFoundCarriesHandlerName() {
        var exception = new CQRSHandlerNotFoundException("createOrderCommandHandler");

        assertThat(exception).isInstanceOf(ApplicationException.class);
        assertThat(exception.getMessage()).isEqualTo("message.exception.technical.cqrs.handler-not-found");
        assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(exception.getHandlerName()).isEqualTo("createOrderCommandHandler");
    }

    @Test
    void unsupportedLanguageIsNotAcceptable() {
        var exception = new UnSupportedLanguage();

        assertThat(exception).isInstanceOf(ApplicationException.class);
        assertThat(exception.getMessage()).isEqualTo("message.exception.technical.i18n.unsupported-language");
        assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.NOT_ACCEPTABLE);
    }
}
