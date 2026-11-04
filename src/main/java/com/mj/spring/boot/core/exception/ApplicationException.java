package com.mj.spring.boot.core.exception;

import org.springframework.http.HttpStatus;

/**
 * <p><b>Project:</b> mini-order-system</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 02-11-2026
 * @since 1.0.0
 */

public final class ApplicationException extends RuntimeException {

    private HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;

    public ApplicationException() {
        super("message.exception.system.unknown");
    }

    public ApplicationException(String messageKey) {
        super(messageKey);
    }

    public ApplicationException(String messageKey, HttpStatus httpStatus) {
        super(messageKey);
        this.httpStatus = httpStatus;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    @Override
    public String getMessage() {
        return super.getMessage();
    }
}
