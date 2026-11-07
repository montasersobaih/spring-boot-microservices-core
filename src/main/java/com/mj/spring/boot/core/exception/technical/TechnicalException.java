package com.mj.spring.boot.core.exception.technical;

import com.mj.spring.boot.core.exception.BaseException;
import org.springframework.http.HttpStatus;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 07-11-2026
 * @since 1.0.0
 */

public class TechnicalException extends BaseException {

    public TechnicalException() {
        this("unhandled");
    }

    public TechnicalException(String message) {
        this(message, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public TechnicalException(String message, HttpStatus httpStatus) {
        super("technical." + message, httpStatus);
    }
}
