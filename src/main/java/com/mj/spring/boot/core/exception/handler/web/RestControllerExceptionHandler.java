package com.mj.spring.boot.core.exception.handler.web;

import com.mj.spring.boot.core.exception.technical.TechnicalException;
import com.mj.spring.boot.core.response.ApiError;
import com.mj.spring.boot.core.response.ApiResponse;
import java.util.Objects;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.core.exc.StreamReadException;
import tools.jackson.databind.DatabindException;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 04-11-2026
 * @since 1.0.0
 */

@RestControllerAdvice(annotations = RestController.class)
public final class RestControllerExceptionHandler extends RestBaseExceptionHandler {

    public RestControllerExceptionHandler(MessageSource messageSource) {
        super(messageSource);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ApiResponse<?> handle(HttpMessageNotReadableException exception) {
        Throwable caused = exception.getCause();

        if (caused instanceof DatabindException e) {
            return handle(e);
        } else if (caused instanceof StreamReadException e) {
            return handle(e);
        }

        log.error("HttpMessageNotReadableException: {}", exception.getMessage());
        return error(new TechnicalException(exception));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<?> handle(MethodArgumentNotValidException exception) {
        var reasons = exception.getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .filter(Objects::nonNull)
                .map(this::translateMessage)
                .toList();

        log.warn("MethodArgumentNotReadableException: {}", exception.getMessage());
        return new ApiResponse<>(new ApiError(HttpStatus.BAD_REQUEST, reasons));
    }
}
