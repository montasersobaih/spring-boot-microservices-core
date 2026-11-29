package com.mj.spring.boot.core.autoconfigure;

import com.mj.spring.boot.core.command.DefaultCommandExecutor;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

class CQRSAutoConfigurationTest {

    private CQRSAutoConfiguration configuration = new CQRSAutoConfiguration();

    @Test
    void createsDefaultCommandExecutor() {
        var executor = configuration.executor(Mockito.mock(ApplicationContext.class));
        assertThat(executor).isInstanceOf(DefaultCommandExecutor.class);
    }

    @Test
    void isProxyableAndDoesNotDeclareAutowiredInjection() throws NoSuchMethodException {
        assertThat(Modifier.isFinal(CQRSAutoConfiguration.class.getModifiers())).isFalse();

        var executor = CQRSAutoConfiguration.class.getDeclaredMethod("executor", ApplicationContext.class);
        assertThat(executor.isAnnotationPresent(Autowired.class)).isFalse();
        assertThat(executor.isAnnotationPresent(ConditionalOnMissingBean.class)).isTrue();
    }
}
