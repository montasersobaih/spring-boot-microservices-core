package com.mj.spring.boot.core.exception.handler.web;

import com.mj.spring.boot.core.exception.technical.TechnicalException;
import com.mj.spring.boot.core.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 04-11-2026
 * @since 1.0.0
 */

@RestControllerAdvice(annotations = RestController.class)
public final class RestDataSourceExceptionHandler extends RestBaseExceptionHandler {

    private static final String DUPLICATE_ENTRY = "Duplicate entry";

    @Autowired
    public RestDataSourceExceptionHandler(MessageSource messageSource) {
        super(messageSource);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ApiResponse<?> handle(DataIntegrityViolationException exception) {
        var message = exception.getMostSpecificCause().getMessage();
        log.warn("Data integrity violation: {}", message);
        return error(new TechnicalException());
    }
}
