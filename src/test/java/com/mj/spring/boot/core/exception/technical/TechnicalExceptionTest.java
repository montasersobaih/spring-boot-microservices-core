package com.mj.spring.boot.core.exception.technical;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 07-11-2026
 * @since 1.0.0
 */

class TechnicalExceptionTest {

    @Test
    void handlesApplicationExceptionWithItsStatus() {
        var exception = new TechnicalException();

        assertThat(exception.getMessage()).isEqualTo("exception.technical.unhandled");
        assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Nested
    class UnSupportedLanguageTest {

        @Test
        void unsupportedLanguageIsNotAcceptable() {
            var exception = new UnSupportedLanguage();

            assertThat(exception).isInstanceOf(TechnicalException.class);
            assertThat(exception.getMessage()).isEqualTo("exception.technical.i18n.unsupported-language");
            assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.NOT_ACCEPTABLE);
        }
    }

    @Nested
    class CQRSHandlerNotFoundExceptionTest {

        @Test
        void cqrsHandlerNotFoundCarriesHandlerName() {
            var exception = new CQRSHandlerNotFoundException("createOrderCommandHandler");

            assertThat(exception).isInstanceOf(TechnicalException.class);
            assertThat(exception.getMessage()).isEqualTo("exception.technical.cqrs.handler-not-found");
            assertThat(exception.getHttpStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
            assertThat(exception.getHandlerName()).isEqualTo("createOrderCommandHandler");
        }
    }
}
