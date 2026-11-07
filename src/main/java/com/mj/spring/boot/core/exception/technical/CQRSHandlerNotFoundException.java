package com.mj.spring.boot.core.exception.technical;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 04-11-2026
 * @since 1.0.0
 */

public final class CQRSHandlerNotFoundException extends TechnicalException {

    private final String handlerName;

    public CQRSHandlerNotFoundException(String handlerName) {
        super("cqrs.handler-not-found");
        this.handlerName = handlerName;
    }

    public String getHandlerName() {
        return handlerName;
    }
}
