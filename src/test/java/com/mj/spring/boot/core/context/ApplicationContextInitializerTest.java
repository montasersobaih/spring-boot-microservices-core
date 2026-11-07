package com.mj.spring.boot.core.context;

import com.mj.spring.boot.core.support.TestFixtures;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.ConfigurableApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

class ApplicationContextInitializerTest {

    @BeforeEach
    void resetBefore() {
        TestFixtures.resetApplicationContextHolder();
    }

    @AfterEach
    void resetAfter() {
        TestFixtures.resetApplicationContextHolder();
    }

    @Test
    void storesApplicationContextInHolder() {
        var context = Mockito.mock(ConfigurableApplicationContext.class);
        new ApplicationContextInitializer().initialize(context);
        assertThat(ApplicationContextHolder.getContext()).isSameAs(context);
    }
}
