package com.mj.spring.boot.core.autoconfigure;

import java.nio.charset.StandardCharsets;
import org.springframework.context.support.ResourceBundleMessageSource;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * <p>
 * This auto-configuration is deprecated and will be removed once the
 * alternative configuration defined in
 * {@code src/main/resources/common-core.yml} has been verified to work correctly.
 * </p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 05-11-2026
 * @since 1.0.0
 */

// @AutoConfiguration
@Deprecated(forRemoval = true)
public final class MessageSourceAutoConfiguration {

    // @Bean
    // @ConditionalOnMissingBean(MessageSource.class)
    ResourceBundleMessageSource messageSource() {
        var messageSource = new ResourceBundleMessageSource();
        messageSource.setBasenames("default-messages", "messages");
        messageSource.setDefaultEncoding(StandardCharsets.UTF_8.name());
        messageSource.setUseCodeAsDefaultMessage(true);
        messageSource.setFallbackToSystemLocale(true);
        return messageSource;
    }
}
