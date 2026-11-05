package com.mj.spring.boot.core.jackson.deserializer;

import java.util.Locale;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.deser.std.StdScalarDeserializer;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 03-11-2026
 * @since 1.0.0
 */
public final class StringToLowerCaseDeserializer extends StdScalarDeserializer<String> {

    public StringToLowerCaseDeserializer() {
        super(String.class);
    }

    @Override
    public String deserialize(JsonParser parser, DeserializationContext context) {
        return switch (parser.currentToken()) {
            case VALUE_STRING -> parser.getString().trim().toLowerCase(Locale.ROOT);
            default -> null;
        };
    }
}
