package com.mj.spring.boot.core.configuration;

import java.util.Locale;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

/**
 * <p><b>Project:</b> mini-order-system</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 04-11-2026
 * @since 1.0.0
 */

@Configuration
@ConditionalOnWebApplication
class LocaleResolverConfiguration {

    @Bean
    SessionLocaleResolver localeResolver() {
        return new SessionLocaleResolver() {{
            setDefaultLocale(Locale.US);
        }};
    }
}
