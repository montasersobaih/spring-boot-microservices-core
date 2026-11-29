package com.mj.spring.boot.core.command;

import com.mj.spring.boot.core.utilities.StringUtils;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 29-10-2026
 * @since 1.0.0
 */

public interface Command<R> {

    default String getHandlerName() {
        return StringUtils.deCapitalize(getClass().getSimpleName()).concat("Handler");
    }
}
