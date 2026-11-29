package com.mj.spring.boot.core.autoconfigure;

import com.mj.spring.boot.core.exception.handler.web.RestTechnicalExceptionHandler;
import com.mj.spring.boot.core.exception.handler.web.RestDataSourceExceptionHandler;
import com.mj.spring.boot.core.exception.handler.web.RestSecurityExceptionHandler;
import com.mj.spring.boot.core.exception.handler.web.RestValidationExceptionHandler;
import com.mj.spring.boot.core.exception.handler.web.RestControllerExceptionHandler;
import com.mj.spring.boot.core.support.TestFixtures;
import java.util.Objects;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mock.web.MockServletContext;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

class ExceptionHandlingAutoConfigurationTest {

    private AnnotationConfigWebApplicationContext context;

    @AfterEach
    void closeContext() {
        if (Objects.nonNull(context)) {
            context.close();
        }
    }

    @Test
    void registersEveryExceptionHandlerAdvice() {
        context = new AnnotationConfigWebApplicationContext();
        context.setServletContext(new MockServletContext());
        context.register(
                ExceptionHandlingAutoConfiguration.class,
                ExceptionHandlingAutoConfiguration.DaoExceptionHandlingConfiguration.class,
                ExceptionHandlingAutoConfiguration.SecurityExceptionHandlingConfiguration.class,
                ExceptionHandlingAutoConfiguration.ValidationExceptionHandlingConfiguration.class,
                ExceptionHandlingAutoConfiguration.WebMvcExceptionHandlingConfiguration.class,
                MessageSourceConfiguration.class);
        context.refresh();

        assertThat(context.getBean(RestTechnicalExceptionHandler.class)).isNotNull();
        assertThat(context.getBean(RestDataSourceExceptionHandler.class)).isNotNull();
        assertThat(context.getBean(RestSecurityExceptionHandler.class)).isNotNull();
        assertThat(context.getBean(RestValidationExceptionHandler.class)).isNotNull();
        assertThat(context.getBean(RestControllerExceptionHandler.class)).isNotNull();
    }

    @Configuration(proxyBeanMethods = false)
    static class MessageSourceConfiguration {

        @Bean
        org.springframework.context.MessageSource messageSource() {
            return TestFixtures.messageSource();
        }
    }
}
