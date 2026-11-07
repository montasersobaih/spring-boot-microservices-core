package com.mj.spring.boot.core.exception.handler;

import com.mj.spring.boot.core.exception.technical.TechnicalException;
import com.mj.spring.boot.core.response.ApiError;
import com.mj.spring.boot.core.response.ApiResponse;
import java.util.List;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 03-11-2026
 * @since 1.0.0
 */

@RestControllerAdvice
public final class SecurityExceptionHandler extends BaseExceptionHandler {

    public SecurityExceptionHandler(MessageSource messageSource) {
        super(messageSource);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ApiResponse<?> handle(AccessDeniedException exception) {
        log.warn("Access denied: {}", exception.getMessage());
        // HttpStatus.FORBIDDEN
        return error(new TechnicalException());
    }
}
