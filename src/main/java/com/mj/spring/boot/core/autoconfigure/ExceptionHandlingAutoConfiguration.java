package com.mj.spring.boot.core.autoconfigure;

import com.mj.spring.boot.core.exception.handler.web.RestTechnicalExceptionHandler;
import com.mj.spring.boot.core.exception.handler.web.RestDataSourceExceptionHandler;
import com.mj.spring.boot.core.exception.handler.web.RestSecurityExceptionHandler;
import com.mj.spring.boot.core.exception.handler.web.RestValidationExceptionHandler;
import com.mj.spring.boot.core.exception.handler.web.RestControllerExceptionHandler;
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
    RestTechnicalExceptionHandler applicationExceptionHandler(MessageSource messageSource) {
        return new RestTechnicalExceptionHandler(messageSource);
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = "org.springframework.dao.DataIntegrityViolationException")
    static class DaoExceptionHandlingConfiguration {

        @Bean
        @ConditionalOnMissingBean
        RestDataSourceExceptionHandler daoExceptionHandler(MessageSource messageSource) {
            return new RestDataSourceExceptionHandler(messageSource);
        }
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = "org.springframework.security.access.AccessDeniedException")
    static class SecurityExceptionHandlingConfiguration {

        @Bean
        @ConditionalOnMissingBean
        RestSecurityExceptionHandler securityExceptionHandler(MessageSource messageSource) {
            return new RestSecurityExceptionHandler(messageSource);
        }
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = "jakarta.validation.ConstraintViolationException")
    static class ValidationExceptionHandlingConfiguration {

        @Bean
        @ConditionalOnMissingBean
        RestValidationExceptionHandler validationExceptionHandler(MessageSource messageSource) {
            return new RestValidationExceptionHandler(messageSource);
        }
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = "org.springframework.web.servlet.DispatcherServlet")
    static class WebMvcExceptionHandlingConfiguration {

        @Bean
        @ConditionalOnMissingBean
        RestControllerExceptionHandler webMvcExceptionHandler(MessageSource messageSource) {
            return new RestControllerExceptionHandler(messageSource);
        }
    }
}
