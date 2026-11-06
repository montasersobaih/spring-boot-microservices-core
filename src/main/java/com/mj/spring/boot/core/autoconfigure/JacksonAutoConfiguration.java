package com.mj.spring.boot.core.autoconfigure;

import com.mj.spring.boot.core.jackson.deserializer.StringToLowerCaseDeserializer;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import tools.jackson.databind.module.SimpleModule;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 03-11-2026
 * @since 1.0.0
 */

@AutoConfiguration
@ConditionalOnClass(name = "tools.jackson.databind.json.JsonMapper")
public class JacksonAutoConfiguration {

    @Bean
    JsonMapperBuilderCustomizer lowercaseStringValuesCustomizer() {
        return builder -> {
            var module = new SimpleModule("common-core-string-module");
            module.addDeserializer(String.class, new StringToLowerCaseDeserializer());
            builder.addModule(module);
        };
    }
}
