package com.mj.spring.boot.core.configuration.jackson.converter;

import java.util.Optional;
import tools.jackson.databind.util.StdConverter;

/**
 * <p><b>Project:</b> mini-order-system</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 03-11-2026
 * @since 1.0.0
 */

public final class StringToUpperCaseConverter extends StdConverter<String, String> {

    @Override
    public String convert(String value) {
        return Optional.ofNullable(value).map(String::toUpperCase).orElse(null);
    }
}

