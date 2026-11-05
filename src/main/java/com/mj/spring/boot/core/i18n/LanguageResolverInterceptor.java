package com.mj.spring.boot.core.i18n;

import com.mj.spring.boot.core.utilities.StringUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Locale;
import java.util.Optional;
import org.springframework.http.HttpHeaders;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.LocaleResolver;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 04-11-2026
 * @since 1.0.0
 */

public final class LanguageResolverInterceptor implements HandlerInterceptor {

    private final LocaleResolver resolver;

    public LanguageResolverInterceptor(LocaleResolver resolver) {
        this.resolver = resolver;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        Optional.of(HttpHeaders.ACCEPT_LANGUAGE)
                .map(request::getHeader)
                .filter(StringUtils::isNotEmpty)
                .map(String::toLowerCase)
                .map(Locale::new)
                .or(() -> Optional.of(Locale.ENGLISH))
                .ifPresent(locale -> resolver.setLocale(request, response, locale));
        return true;
    }
}
