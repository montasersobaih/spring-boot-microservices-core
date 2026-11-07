package com.mj.spring.boot.core.support;

import com.mj.spring.boot.core.context.ApplicationContextHolder;
import java.lang.reflect.Field;
import org.springframework.context.support.ResourceBundleMessageSource;

/**
 * Shared helpers for the unit tests.
 */

public final class TestFixtures {

    private TestFixtures() {}

    public static ResourceBundleMessageSource messageSource() {
        var messageSource = new ResourceBundleMessageSource();
        messageSource.setBasenames("default-messages", "messages");
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setUseCodeAsDefaultMessage(true);
        messageSource.setFallbackToSystemLocale(true);
        return messageSource;
    }

    public static void resetApplicationContextHolder() {
        try {
            Field field = ApplicationContextHolder.class.getDeclaredField("context");
            field.setAccessible(true);
            field.set(null, null);
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to reset ApplicationContextHolder", exception);
        }
    }
}
