package com.mj.spring.boot.core.autoconfigure;

import static org.assertj.core.api.Assertions.assertThat;

import com.mj.spring.boot.core.i18n.LanguageResolverInterceptor;
import com.mj.spring.boot.core.i18n.RestTemplateLanguageInterceptor;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

class I18nAutoConfigurationTest {

    private final I18nAutoConfiguration configuration = new I18nAutoConfiguration();

    @Test
    void createsAcceptHeaderLocaleResolverWithEnglishDefault() {
        var resolver = configuration.localeResolver();

        assertThat(resolver).isInstanceOf(AcceptHeaderLocaleResolver.class);
        assertThat(resolver.resolveLocale(new MockHttpServletRequest())).isEqualTo(Locale.ENGLISH);
    }

    @Test
    void createsRestTemplateWithLanguageInterceptor() {
        var restTemplate = configuration.restTemplate();

        assertThat(restTemplate.getInterceptors())
                .hasAtLeastOneElementOfType(RestTemplateLanguageInterceptor.class);
    }

    @Test
    @SuppressWarnings("removal")
    void legacyWebMvcConfigurerRegistersLanguageInterceptor() {
        var registry = new ExposedInterceptorRegistry();

        configuration.webMvcConfigurer().addInterceptors(registry);

        assertThat(registry.interceptors())
                .hasAtLeastOneElementOfType(LanguageResolverInterceptor.class);
    }

    private static final class ExposedInterceptorRegistry extends InterceptorRegistry {

        private List<Object> interceptors() {
            return getInterceptors();
        }
    }
}
