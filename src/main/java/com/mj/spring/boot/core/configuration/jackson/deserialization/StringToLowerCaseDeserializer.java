package com.mj.spring.boot.core.configuration.jackson.deserialization;

import java.util.Optional;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.deser.std.StdScalarDeserializer;

/**
 * <p><b>Project:</b> mini-order-system</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 03-11-2026
 * @since 1.0.0
 */

/*
 * JsonDeserializer<T>
 * StdDeserializer<T> is a general-purpose base class for implementing deserializers for different
 * Java types, including complex objects and scalar values.
 * While
 * StdScalarDeserializer<T> extends StdDeserializer<T> and is specifically intended for scalar types.
 * Scalar types: Byte, Short, Integer, Long, Float, Double, Boolean, String, BigInteger, and BigDecimal*/
public final class StringToLowerCaseDeserializer extends StdScalarDeserializer<String> {

    public StringToLowerCaseDeserializer() {
        super(String.class);
    }

    @Override
    public String deserialize(JsonParser p, DeserializationContext ctxt) {
        return switch (p.currentToken()) {
            case VALUE_STRING -> {
                yield Optional.of(p)
                        .map(JsonParser::getText)
                        .map(String::toLowerCase)
                        .map(String::trim)
                        .orElse(null);
            }
            default -> null;
        };
    }
}
