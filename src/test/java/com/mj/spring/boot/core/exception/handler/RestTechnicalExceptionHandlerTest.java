package com.mj.spring.boot.core.exception.handler;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import com.mj.spring.boot.core.exception.handler.web.RestTechnicalExceptionHandler;
import com.mj.spring.boot.core.exception.technical.CQRSHandlerNotFoundException;
import com.mj.spring.boot.core.exception.technical.TechnicalException;
import com.mj.spring.boot.core.exception.technical.UnSupportedLanguage;
import com.mj.spring.boot.core.support.TestFixtures;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;

import static org.assertj.core.api.Assertions.assertThat;

class RestTechnicalExceptionHandlerTest {

    private final RestTechnicalExceptionHandler handler =
            new RestTechnicalExceptionHandler(TestFixtures.messageSource());

    @AfterEach
    void resetLocale() {
        LocaleContextHolder.resetLocaleContext();
    }

    @Test
    void handlesApplicationExceptionWithItsStatus() {
        var response = handler.handle(new TechnicalException());

        assertThat(response.success()).isFalse();
        assertThat(response.error().code()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
        assertThat(response.error().status()).isEqualTo("Internal Server Error");
        assertThat(response.error().reasons())
                .containsExactly("An unhandled error occurred. Please contact support if the problem persists.");
    }

    @Test
    void handlesUnsupportedLanguageWithNotAcceptableStatus() {
        var response = handler.handle(new UnSupportedLanguage());

        assertThat(response.error().code()).isEqualTo(HttpStatus.NOT_ACCEPTABLE.value());
        assertThat(response.error().reasons()).containsExactly("Unsupported language.");
    }

    @Test
    void handlesCqrsHandlerNotFoundAsUnknownServerError() {
        var exception = new CQRSHandlerNotFoundException("createOrderCommandHandler");

        var response = handler.handle(exception);

        assertThat(response.error().code()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
        assertThat(response.error().reasons())
                .containsExactly("An unhandled error occurred. Please contact support if the problem persists.");
    }

    @Test
    void logsMissingCqrsHandlerAsErrorIncludingHandlerName() {
        var logger = (Logger) LoggerFactory.getLogger(RestTechnicalExceptionHandler.class);
        var appender = new ListAppender<ILoggingEvent>();
        appender.start();
        logger.addAppender(appender);

        try {
            handler.handle(new CQRSHandlerNotFoundException("createOrderCommandHandler"));

            assertThat(appender.list).anySatisfy(event -> {
                assertThat(event.getLevel()).isEqualTo(Level.ERROR);
                assertThat(event.getFormattedMessage()).contains("createOrderCommandHandler");
            });
        } finally {
            logger.detachAppender(appender);
            appender.stop();
        }
    }

    @Test
    void translatesUsingCurrentLocale() {
        LocaleContextHolder.setLocale(java.util.Locale.forLanguageTag("ar"));

        var response = handler.handle(new TechnicalException());

        assertThat(response.error().reasons())
                .containsExactly("حدث خطأ غير متوقع. يُرجى التواصل مع الدعم الفني إذا استمرت المشكلة.");
    }
}
