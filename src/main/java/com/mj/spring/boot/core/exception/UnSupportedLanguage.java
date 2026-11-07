package com.mj.spring.boot.core.exception;

import org.springframework.http.HttpStatus;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 06-11-2026
 * @since 1.0.0
 */

public final class UnSupportedLanguage extends ApplicationException{

    public UnSupportedLanguage() {
        super("message.exception.technical.i18n.unsupported-language", HttpStatus.NOT_ACCEPTABLE);
    }
}
