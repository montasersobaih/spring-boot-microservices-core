package com.mj.spring.boot.core.command;

import com.mj.spring.boot.core.exception.technical.CQRSHandlerNotFoundException;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.ApplicationContext;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 29-10-2026
 * @since 1.0.0
 */

public final class DefaultCommandExecutor implements CommandExecutor {

    private final ApplicationContext context;

    public DefaultCommandExecutor(ApplicationContext context) {
        this.context = context;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends Command<R>, R> R execute(T command) {
        var handlerName = command.getHandlerName();

        try {
            return ((CommandHandler<T, R>) context.getBean(handlerName)).handle(command);
        } catch (NoSuchBeanDefinitionException ex) {
            throw new CQRSHandlerNotFoundException(handlerName);
        }
    }
}
