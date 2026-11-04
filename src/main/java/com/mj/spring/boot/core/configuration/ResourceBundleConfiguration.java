package com.mj.spring.boot.core.configuration;

import java.nio.charset.StandardCharsets;
import org.springframework.context.support.ResourceBundleMessageSource;

/**
 * <p><b>Project:</b> mini-order-system</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 04-11-2026
 * @since 1.0.0
 */

/**
 * @deprecated This configuration is deprecated because its functionality is now
 *             provided through the default {@code src/main/resources/application.yml}
 *             configuration.
 * It is scheduled for removal in a future release.
 */
//@Configuration
@Deprecated(since = "2026-11-04", forRemoval = true)
class ResourceBundleConfiguration {

    //@Autowired
    void configure(ResourceBundleMessageSource messageSource) {
        messageSource.setBasenames("default-messages", "messages");
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setUseCodeAsDefaultMessage(true);
        messageSource.setFallbackToSystemLocale(true);
    }
}

