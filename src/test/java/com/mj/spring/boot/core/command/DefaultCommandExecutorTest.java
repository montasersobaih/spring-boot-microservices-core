package com.mj.spring.boot.core.command;

import com.mj.spring.boot.core.exception.CQRSHandlerNotFoundException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class DefaultCommandExecutorTest {

    private ApplicationContext context;

    private CommandExecutor executor;

    @BeforeEach
    void setup() {
        this.context = Mockito.mock(ApplicationContext.class);
        this.executor = new DefaultCommandExecutor(context);
    }

    @Test
    @SuppressWarnings("unchecked")
    void delegatesToResolvedHandler() {
        var command = new TestCommand();
        CommandHandler<TestCommand, String> handler = Mockito.mock(CommandHandler.class);

        Mockito.when(context.getBean("testCommandHandler")).thenReturn(handler);
        Mockito.when(handler.handle(command)).thenReturn("result");

        var result = executor.execute(command);

        assertThat(result).isEqualTo("result");
        Mockito.verify(handler).handle(command);
    }

    @Test
    void throwsTranslatedExceptionWhenHandlerIsMissing() {
        Mockito.when(context.getBean(any(String.class)))
                .thenThrow(new NoSuchBeanDefinitionException("testCommandHandler"));

        assertThatThrownBy(() -> executor.execute(new TestCommand()))
                .isInstanceOf(CQRSHandlerNotFoundException.class)
                .hasMessage("message.exception.cqrs.handler-not-found")
                .satisfies(exception -> assertThat(((CQRSHandlerNotFoundException) exception)
                        .getHandlerName()).isEqualTo("testCommandHandler"));
    }

    @Test
    void propagatesHandlerFailures() {
        CommandHandler<TestCommand, String> handler = command -> {
            throw new IllegalStateException("boom");
        };
        Mockito.when(context.getBean("testCommandHandler")).thenReturn(handler);

        assertThatThrownBy(() -> executor.execute(new TestCommand()))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("boom");
    }

    private static final class TestCommand implements Command<String> {}
}
