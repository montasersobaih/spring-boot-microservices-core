package com.mj.spring.boot.core.i18n;

import java.io.IOException;
import java.util.Locale;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpResponse;

import static org.assertj.core.api.Assertions.assertThat;

class RestTemplateLanguageInterceptorTest {

    private final RestTemplateLanguageInterceptor interceptor = new RestTemplateLanguageInterceptor();

    private final ClientHttpRequestExecution requestExecutor = Mockito.mock(ClientHttpRequestExecution.class);

    private HttpRequest request;

    private HttpHeaders headers;

    private ClientHttpRequestExecution execution;


    @BeforeEach
    void setUp() throws IOException {
        headers = Mockito.mock(HttpHeaders.class);
        request = Mockito.mock(HttpRequest.class);
        Mockito.when(request.getHeaders()).thenReturn(headers);

        execution = Mockito.mock(ClientHttpRequestExecution.class);
    }

    @AfterEach
    void resetLocale() {
        LocaleContextHolder.resetLocaleContext();
    }

    @Test
    void propagatesLocaleAsAcceptLanguageHeader() throws IOException {
        var expectedResponse = Mockito.mock(ClientHttpResponse.class);
        LocaleContextHolder.setLocale(Locale.forLanguageTag("ar-SA"));
        byte[] body = {1, 2, 3};

        Mockito.when(execution.execute(request, body)).thenReturn(expectedResponse);
        ClientHttpResponse result = interceptor.intercept(request, body, execution);

        assertThat(result).isSameAs(expectedResponse);
        Mockito.verify(headers).set(HttpHeaders.ACCEPT_LANGUAGE, "ar-SA");
        Mockito.verify(execution).execute(request, body);
    }

    @Test
    void propagatesEnglishLocale() throws IOException {
        LocaleContextHolder.setLocale(Locale.ENGLISH);
        interceptor.intercept(request, new byte[0], execution);
        Mockito.verify(headers).set(HttpHeaders.ACCEPT_LANGUAGE, "en");
    }

    @Test
    void usesLanguageTagFormat() throws IOException {
        LocaleContextHolder.setLocale(Locale.forLanguageTag("zh-Hant-TW"));
        interceptor.intercept(request, new byte[0], execution);
        Mockito.verify(headers).set(HttpHeaders.ACCEPT_LANGUAGE, "zh-Hant-TW");
    }

    @Test
    void onlyModifiesAcceptLanguageHeader() throws IOException {
        LocaleContextHolder.setLocale(Locale.ENGLISH);
        interceptor.intercept(request, new byte[0], execution);

        Mockito.verify(headers).set(HttpHeaders.ACCEPT_LANGUAGE, "en");
        Mockito.verifyNoMoreInteractions(headers);
    }
}