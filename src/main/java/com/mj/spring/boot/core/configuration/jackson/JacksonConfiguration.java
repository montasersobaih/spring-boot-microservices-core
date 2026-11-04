package com.mj.spring.boot.core.configuration.jackson;

import com.mj.spring.boot.core.configuration.jackson.deserialization.StringToLowerCaseDeserializer;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.JacksonModule;
import tools.jackson.databind.module.SimpleModule;

/**
 * <p><b>Project:</b> mini-order-system</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 03-11-2026
 * @since 1.0.0
 */

@Configuration
@ConditionalOnClass(name = "tools.jackson.databind.json.JsonMapper")
class JacksonConfiguration {

    @Bean
    JsonMapperBuilderCustomizer configure() {
        return builder -> builder.addModule(initializeCustomDeserializers());
    }

    private JacksonModule initializeCustomDeserializers() {
        SimpleModule module = new SimpleModule();
        module.addDeserializer(String.class, new StringToLowerCaseDeserializer());
        return module;
    }
}
