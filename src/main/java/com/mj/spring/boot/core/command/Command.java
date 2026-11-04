package com.mj.spring.boot.core.command;

import com.mj.spring.boot.core.utilities.StringUtils;
import java.util.Optional;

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
        return Optional.of(this)
                .map(Object::getClass)
                .map(Class::getSimpleName)
                .map(StringUtils::decapitalize)
                .map(commandName -> commandName.concat("Handler"))
                .orElse("");
    }
}
