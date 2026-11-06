package com.mj.spring.boot.core.autoconfigure;

import com.mj.spring.boot.core.i18n.LanguageResolverInterceptor;
import com.mj.spring.boot.core.i18n.RestTemplateLanguageInterceptor;
import java.util.Locale;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 04-11-2026
 * @since 1.0.0
 */

@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class I18nAutoConfiguration {

    @Bean
    LocaleResolver localeResolver() {
        var resolver = new AcceptHeaderLocaleResolver();
        resolver.setDefaultLocale(Locale.ENGLISH);
        return resolver;
    }

    /*
     * The following WebMvcConfiguration will be removed once
     * making sure that spring could detect and use AcceptHeaderLocaleResolver
     * in incoming http requests
     */
    // @Bean
    @Deprecated(forRemoval = true)
    WebMvcConfigurer webMvcConfigurer() {
        return new WebMvcConfigurer() {

            @Override
            public void addInterceptors(InterceptorRegistry registry) {
                registry.addInterceptor(new LanguageResolverInterceptor(localeResolver()));
            }
        };
    }

    @Bean
    @ConditionalOnClass(name = "org.springframework.web.client.RestTemplate")
    RestTemplate restTemplate() {
        var template = new RestTemplate();
        template.getInterceptors().add(new RestTemplateLanguageInterceptor());
        return template;
    }
}
