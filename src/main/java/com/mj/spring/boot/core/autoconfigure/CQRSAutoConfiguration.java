package com.mj.spring.boot.core.autoconfigure;

import com.mj.spring.boot.core.command.CommandExecutor;
import com.mj.spring.boot.core.command.DefaultCommandExecutor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 04-11-2026
 * @since 1.0.0
 */

@AutoConfiguration
public final class CQRSAutoConfiguration {

    @Bean
    @Autowired
    @ConditionalOnMissingBean(CommandExecutor.class)
    CommandExecutor executor(ApplicationContext applicationContext) {
        return new DefaultCommandExecutor(applicationContext);
    }
}
