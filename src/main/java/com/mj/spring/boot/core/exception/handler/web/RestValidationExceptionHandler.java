package com.mj.spring.boot.core.exception.handler.web;

import com.mj.spring.boot.core.response.ApiError;
import com.mj.spring.boot.core.response.ApiResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 03-11-2026
 * @since 1.0.0
 */

@RestControllerAdvice(annotations = RestController.class)
public final class RestValidationExceptionHandler extends RestBaseExceptionHandler {

    public RestValidationExceptionHandler(MessageSource messageSource) {
        super(messageSource);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ApiResponse<?> handleConstraintViolation(ConstraintViolationException exception) {
        var violations = exception.getConstraintViolations()
                .stream()
                .map(ConstraintViolation::getMessage)
                .map(super::translateMessage)
                .toList();

        log.warn("Constraint violation: {}", violations);
        return new ApiResponse<>(new ApiError(HttpStatus.BAD_REQUEST, violations));
    }
}
