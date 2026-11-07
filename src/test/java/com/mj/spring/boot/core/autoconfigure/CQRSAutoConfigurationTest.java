package com.mj.spring.boot.core.autoconfigure;

import com.mj.spring.boot.core.command.DefaultCommandExecutor;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

class CQRSAutoConfigurationTest {

    private CQRSAutoConfiguration configuration = new CQRSAutoConfiguration();

    @Test
    void createsDefaultCommandExecutor() {
        var executor = configuration.executor(Mockito.mock(ApplicationContext.class));
        assertThat(executor).isInstanceOf(DefaultCommandExecutor.class);
    }
}
