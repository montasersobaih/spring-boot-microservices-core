package com.mj.spring.boot.core.exception.handler;

import com.mj.spring.boot.core.exception.handler.web.RestControllerExceptionHandler;
import com.mj.spring.boot.core.exception.technical.TechnicalException;
import com.mj.spring.boot.core.support.TestFixtures;
import java.lang.reflect.Method;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.mock.http.MockHttpInputMessage;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import tools.jackson.core.JacksonException;
import tools.jackson.core.exc.StreamReadException;
import tools.jackson.databind.DatabindException;

import static org.assertj.core.api.Assertions.assertThat;

class RestControllerExceptionHandlerTest {

    private static final String UNKNOWN_MESSAGE =
            "An unhandled error occurred. Please contact support if the problem persists.";

    private final RestControllerExceptionHandler handler = new RestControllerExceptionHandler(TestFixtures.messageSource());

    @AfterEach
    void resetLocale() {
        LocaleContextHolder.resetLocaleContext();
    }

    @Test
    void handlesDatabindCauseWithItsApplicationExceptionStatus() {
        var databindException = Mockito.mock(DatabindException.class);
        Mockito.when(databindException.getCause())
                .thenReturn(new TechnicalException("unhandled", HttpStatus.CONFLICT));

        var response = handler.handle(this.unreadable(databindException));

        assertThat(response.error().code()).isEqualTo(HttpStatus.CONFLICT.value());
        assertThat(response.error().reasons()).containsExactly(UNKNOWN_MESSAGE);
    }

    @Test
    void handlesStreamReadCauseAsInternalServerError() {
        var streamReadException = Mockito.mock(StreamReadException.class);

        var response = handler.handle(this.unreadable(streamReadException));

        assertThat(response.error().code()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
        assertThat(response.error().reasons()).containsExactly(UNKNOWN_MESSAGE);
    }

    @Test
    void handlesUnrecognizedCauseAsInternalServerError() {
        var response = handler.handle(this.unreadable(new IllegalStateException("boom")));

        assertThat(response.error().code()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
        assertThat(response.error().reasons()).containsExactly(UNKNOWN_MESSAGE);
    }

    @Test
    void handlesMissingCauseAsInternalServerError() {
        var response = handler.handle(this.unreadable(null));
        assertThat(response.error().code()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
    }

    @Test
    void translatesFieldErrorsForInvalidArguments() throws Exception {
        class Controller {
            @SuppressWarnings("unused")
            void handle(String value) {}
        }

        Method method = Controller.class.getDeclaredMethod("handle", String.class);
        var bindingResult = new BeanPropertyBindingResult(new Object(), "sample");
        bindingResult.addError(new FieldError("sample", "value", "exception.technical.unhandled"));
        bindingResult.addError(new FieldError("sample", "ignored", null));
        var exception = new MethodArgumentNotValidException(new MethodParameter(method, 0), bindingResult);

        var response = handler.handle(exception);

        assertThat(response.success()).isFalse();
        assertThat(response.error().code()).isEqualTo(HttpStatus.BAD_REQUEST.value());
        assertThat(response.error().reasons()).containsExactly(UNKNOWN_MESSAGE);
    }

    @Test
    void translatesJacksonExceptionsDirectly() {
        var response = handler.handle(Mockito.mock(JacksonException.class));
        assertThat(response.error().code()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
    }

    private HttpMessageNotReadableException unreadable(Throwable cause) {
        return new HttpMessageNotReadableException("unreadable", cause, new MockHttpInputMessage(new byte[0]));
    }
}
