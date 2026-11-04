package com.mj.spring.boot.core.context;

import java.util.Objects;
import org.springframework.context.ApplicationContext;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 29-10-2026
 * @since 1.0.0
 */

public final class ApplicationContextHolder {

    private static ApplicationContext context;

    public static void setContext(ApplicationContext context) {
        if (Objects.isNull(ApplicationContextHolder.context)) {
            ApplicationContextHolder.context = context;
        }
    }

    public static ApplicationContext getContext() {
        return ApplicationContextHolder.context;
    }
}
