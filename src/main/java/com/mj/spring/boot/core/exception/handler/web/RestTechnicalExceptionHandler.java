package com.mj.spring.boot.core.exception.handler.web;

import com.mj.spring.boot.core.exception.technical.CQRSHandlerNotFoundException;
import com.mj.spring.boot.core.exception.technical.TechnicalException;
import com.mj.spring.boot.core.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 01-11-2026
 * @since 1.0.0
 */

@RestControllerAdvice(annotations = RestController.class)
public final class RestTechnicalExceptionHandler extends RestBaseExceptionHandler {

    @Autowired
    public RestTechnicalExceptionHandler(MessageSource messageSource) {
        super(messageSource);
    }

    @ExceptionHandler(CQRSHandlerNotFoundException.class)
    public ApiResponse<?> handle(CQRSHandlerNotFoundException exception) {
        var message = super.translateMessage(exception.getMessage());
        log.error("CQRS handler not found: {}", message.formatted(exception.getHandlerName()));
        return error(new TechnicalException());
    }

    @ExceptionHandler(TechnicalException.class)
    public ApiResponse<?> handle(TechnicalException exception) {
        log.warn("Application exception: {}", super.translateMessage(exception.getMessage()));
        return error(exception);
    }
}
