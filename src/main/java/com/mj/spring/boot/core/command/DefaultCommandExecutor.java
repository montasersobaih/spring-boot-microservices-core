package com.mj.spring.boot.core.command;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * <p><b>Project:</b> spring-boot-starter-microservice</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 29-10-2026
 * @since 1.0.0
 */

@Component
@ConditionalOnMissingBean(CommandExecutor.class)
final class DefaultCommandExecutor implements CommandExecutor, ApplicationContextAware {

    private ApplicationContext aContext;

    @Override
    public void setApplicationContext(ApplicationContext aContext) throws BeansException {
        this.aContext = aContext;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends Command<R>, R> R execute(T command) {
        var hBeanName = command.getHandlerName();

        try {
            return ((CommandHandler<T, R>) aContext.getBean(hBeanName)).handle(command);
        } catch (NoSuchBeanDefinitionException ex) {
            var messageKey = "";
            throw new RuntimeException(messageKey);
        }
    }
}
