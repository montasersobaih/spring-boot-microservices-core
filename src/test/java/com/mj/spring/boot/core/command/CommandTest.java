package com.mj.spring.boot.core.command;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CommandTest {

    @Test
    void derivesHandlerNameFromCommandClass() {
        class CreateOrder implements Command<String> {}
        assertThat(new CreateOrder().getHandlerName()).isEqualTo("createOrderHandler");
    }

    @Test
    void derivesHandlerNameForAcronymPrefixedCommand() {
        class URLCommand implements Command<Void> {}
        assertThat(new URLCommand().getHandlerName()).isEqualTo("uRLCommandHandler");
    }

    @Test
    void commandHandlerIsFunctional() {
        class CreateOrderCommand implements Command<String> {}
        CommandHandler<CreateOrderCommand, String> handler = command -> "handled";
        assertThat(handler.handle(new CreateOrderCommand())).isEqualTo("handled");
    }
}
