package com.mj.spring.boot.core.exception.handler.web;

import com.mj.spring.boot.core.exception.technical.TechnicalException;
import com.mj.spring.boot.core.response.ApiResponse;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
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
public final class RestSecurityExceptionHandler extends RestBaseExceptionHandler {

    public RestSecurityExceptionHandler(MessageSource messageSource) {
        super(messageSource);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ApiResponse<?> handle(AccessDeniedException exception) {
        log.warn("Access denied: {}", exception.getMessage());
        // HttpStatus.FORBIDDEN
        return error(new TechnicalException("unhandled", HttpStatus.FORBIDDEN));
    }
}
