package com.mj.spring.boot.core.jackson.converter;

import java.util.Optional;
import tools.jackson.databind.util.StdConverter;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 05-11-2026
 * @since 1.0.0
 */

public final class StringToLowerCaseConverter extends StdConverter<String, String> {

    @Override
    public String convert(String value) {
        return Optional.ofNullable(value)
                .map(String::toLowerCase)
                .orElse(null);
    }
}
