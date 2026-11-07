package com.mj.spring.boot.core.exception;

import java.util.Objects;
import org.springframework.http.HttpStatus;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 02-11-2026
 * @since 1.0.0
 */

public class ApplicationException extends RuntimeException {

    private final HttpStatus httpStatus;

    public ApplicationException() {
        this("message.exception.technical.unknown");
    }

    public ApplicationException(String message) {
        this(message, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ApplicationException(String message, HttpStatus httpStatus) {
        super(Objects.requireNonNull(message, "message must not be null"));
        this.httpStatus = Objects.requireNonNull(httpStatus, "httpStatus must not be null");
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
