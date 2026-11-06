package com.mj.spring.boot.core.autoconfigure;

import com.mj.spring.boot.core.exception.handler.ApplicationExceptionHandler;
import com.mj.spring.boot.core.exception.handler.DataSourceExceptionHandler;
import com.mj.spring.boot.core.exception.handler.SecurityExceptionHandler;
import com.mj.spring.boot.core.exception.handler.ValidationExceptionHandler;
import com.mj.spring.boot.core.exception.handler.WebMvcExceptionHandler;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 04-11-2026
 * @since 1.0.0
 */

@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@ConditionalOnClass(name = "org.springframework.web.bind.annotation.RestControllerAdvice")
public class ExceptionHandlingAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    ApplicationExceptionHandler applicationExceptionHandler(MessageSource messageSource) {
        return new ApplicationExceptionHandler(messageSource);
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = "org.springframework.dao.DataIntegrityViolationException")
    static class DaoExceptionHandlingConfiguration {

        @Bean
        @ConditionalOnMissingBean
        DataSourceExceptionHandler daoExceptionHandler(MessageSource messageSource) {
            return new DataSourceExceptionHandler(messageSource);
        }
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = "org.springframework.security.access.AccessDeniedException")
    static class SecurityExceptionHandlingConfiguration {

        @Bean
        @ConditionalOnMissingBean
        SecurityExceptionHandler securityExceptionHandler(MessageSource messageSource) {
            return new SecurityExceptionHandler(messageSource);
        }
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = "jakarta.validation.ConstraintViolationException")
    static class ValidationExceptionHandlingConfiguration {

        @Bean
        @ConditionalOnMissingBean
        ValidationExceptionHandler validationExceptionHandler(MessageSource messageSource) {
            return new ValidationExceptionHandler(messageSource);
        }
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = "org.springframework.web.servlet.DispatcherServlet")
    static class WebMvcExceptionHandlingConfiguration {

        @Bean
        @ConditionalOnMissingBean
        WebMvcExceptionHandler webMvcExceptionHandler(MessageSource messageSource) {
            return new WebMvcExceptionHandler(messageSource);
        }
    }
}
