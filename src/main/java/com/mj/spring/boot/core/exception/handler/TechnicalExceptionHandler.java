package com.mj.spring.boot.core.exception.handler;

import com.mj.spring.boot.core.exception.BaseException;
import com.mj.spring.boot.core.exception.technical.CQRSHandlerNotFoundException;
import com.mj.spring.boot.core.exception.technical.TechnicalException;
import com.mj.spring.boot.core.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 01-11-2026
 * @since 1.0.0
 */

@RestControllerAdvice
public final class TechnicalExceptionHandler extends BaseExceptionHandler {

    @Autowired
    public TechnicalExceptionHandler(MessageSource messageSource) {
        super(messageSource);
    }

    @ExceptionHandler(CQRSHandlerNotFoundException.class)
    public ApiResponse<?> handle(CQRSHandlerNotFoundException exception) {
        var message = super.translateMessage(exception.getMessage());
        log.warn("CQRS handler not found: {}", message.formatted(exception.getHandlerName()));
        return error(new TechnicalException());
    }

    @ExceptionHandler(TechnicalException.class)
    public ApiResponse<?> handle(TechnicalException exception) {
        log.warn("Application exception: {}", super.translateMessage(exception.getMessage()));
        return error(exception);
    }
}
