package com.mj.spring.boot.core.i18n;

import java.util.Locale;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpHeaders;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.web.servlet.LocaleResolver;

import static org.assertj.core.api.Assertions.assertThat;

class LanguageResolverInterceptorTest {

    private final LocaleResolver resolver = Mockito.mock(LocaleResolver.class);

    private final LanguageResolverInterceptor interceptor = new LanguageResolverInterceptor(resolver);

    private MockHttpServletRequest request;

    private MockHttpServletResponse response;

    @BeforeEach
    void setup() {
        request = new MockHttpServletRequest();
        response = new MockHttpServletResponse();
    }

    @Test
    @SuppressWarnings("deprecation")
    void resolvesLocaleFromAcceptLanguageHeader() throws Exception {
        request.addHeader(HttpHeaders.ACCEPT_LANGUAGE, "AR");

        var proceed = interceptor.preHandle(request, response, new Object());

        assertThat(proceed).isTrue();
        Mockito.verify(resolver).setLocale(request, response, new Locale("ar"));
    }

    @Test
    @SuppressWarnings("deprecation")
    void lowercasesCountrySpecificHeader() throws Exception {
        request.addHeader(HttpHeaders.ACCEPT_LANGUAGE, "EN-US");
        interceptor.preHandle(request, response, new Object());
        Mockito.verify(resolver).setLocale(request, response, new Locale("en-us"));
    }

    @Test
    void fallsBackToEnglishWhenHeaderIsMissing() throws Exception {
        interceptor.preHandle(request, response, new Object());
        Mockito.verify(resolver).setLocale(request, response, Locale.ENGLISH);
    }

    @Test
    void fallsBackToEnglishWhenHeaderIsEmpty() throws Exception {
        request.addHeader(HttpHeaders.ACCEPT_LANGUAGE, "");
        interceptor.preHandle(request, response, new Object());
        Mockito.verify(resolver).setLocale(request, response, Locale.ENGLISH);
    }
}
