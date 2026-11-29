package com.mj.spring.boot.core.command;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Method;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

class CommandTest {

    @Test
    void derivesHandlerNameFromCommandClass() {
        class CreateOrder implements Command<String> {}
        assertThat(new CreateOrder().handlerName()).isEqualTo("createOrderHandler");
    }

    @Test
    void derivesHandlerNameForAcronymPrefixedCommand() {
        class URLCommand implements Command<Void> {}
        assertThat(new URLCommand().handlerName()).isEqualTo("uRLCommandHandler");
    }

    @Test
    void handlerNameIsNotExposedAsAJsonProperty() throws Exception {
        class CreateOrder implements Command<String> {

            public String getName() {
                return "create-order";
            }
        }

        var json = JsonMapper.builder().build().writeValueAsString(new CreateOrder());

        assertThat(json).contains("\"name\":\"create-order\"").doesNotContain("handlerName");
        assertThat(Command.class.getDeclaredMethod("handlerName")).isNotNull();
        assertThat(Arrays.stream(Command.class.getDeclaredMethods()).map(Method::getName))
                .doesNotContain("getHandlerName");
    }

    @Test
    void commandHandlerIsFunctional() {
        class CreateOrderCommand implements Command<String> {}
        CommandHandler<CreateOrderCommand, String> handler = command -> "handled";
        assertThat(handler.handle(new CreateOrderCommand())).isEqualTo("handled");
    }
}
