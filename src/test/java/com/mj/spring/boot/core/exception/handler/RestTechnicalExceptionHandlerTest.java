package com.mj.spring.boot.core.exception.handler;

import com.mj.spring.boot.core.exception.handler.web.RestTechnicalExceptionHandler;
import com.mj.spring.boot.core.exception.technical.CQRSHandlerNotFoundException;
import com.mj.spring.boot.core.exception.technical.TechnicalException;
import com.mj.spring.boot.core.exception.technical.UnSupportedLanguage;
import com.mj.spring.boot.core.support.TestFixtures;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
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
    void translatesUsingCurrentLocale() {
        LocaleContextHolder.setLocale(java.util.Locale.forLanguageTag("ar"));

        var response = handler.handle(new TechnicalException());

        assertThat(response.error().reasons())
                .containsExactly("حدث خطأ غير متوقع. يُرجى التواصل مع الدعم الفني إذا استمرت المشكلة.");
    }
}
