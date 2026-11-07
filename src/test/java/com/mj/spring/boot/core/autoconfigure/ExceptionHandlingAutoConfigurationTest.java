package com.mj.spring.boot.core.autoconfigure;

import com.mj.spring.boot.core.exception.handler.ApplicationExceptionHandler;
import com.mj.spring.boot.core.exception.handler.DataSourceExceptionHandler;
import com.mj.spring.boot.core.exception.handler.SecurityExceptionHandler;
import com.mj.spring.boot.core.exception.handler.ValidationExceptionHandler;
import com.mj.spring.boot.core.exception.handler.WebMvcExceptionHandler;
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

        assertThat(context.getBean(ApplicationExceptionHandler.class)).isNotNull();
        assertThat(context.getBean(DataSourceExceptionHandler.class)).isNotNull();
        assertThat(context.getBean(SecurityExceptionHandler.class)).isNotNull();
        assertThat(context.getBean(ValidationExceptionHandler.class)).isNotNull();
        assertThat(context.getBean(WebMvcExceptionHandler.class)).isNotNull();
    }

    @Configuration(proxyBeanMethods = false)
    static class MessageSourceConfiguration {

        @Bean
        org.springframework.context.MessageSource messageSource() {
            return TestFixtures.messageSource();
        }
    }
}
