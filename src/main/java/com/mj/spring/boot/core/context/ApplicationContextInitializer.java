package com.mj.spring.boot.core.context;

import org.springframework.context.ConfigurableApplicationContext;

/**
 * <p><b>Project:</b> mini-order-system</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 28-10-2026
 * @since 1.0.0
 */

public final class ApplicationContextInitializer
        implements org.springframework.context.ApplicationContextInitializer<ConfigurableApplicationContext> {

    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        ApplicationContextHolder.setContext(applicationContext);
    }
}