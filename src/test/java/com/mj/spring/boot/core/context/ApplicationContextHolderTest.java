package com.mj.spring.boot.core.context;

import com.mj.spring.boot.core.support.TestFixtures;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

class ApplicationContextHolderTest {

    @BeforeEach
    void resetBefore() {
        TestFixtures.resetApplicationContextHolder();
    }

    @AfterEach
    void resetAfter() {
        TestFixtures.resetApplicationContextHolder();
    }

    @Test
    void startsWithoutContext() {
        assertThat(ApplicationContextHolder.getContext()).isNull();
    }

    @Test
    void storesOnlyTheFirstContext() {
        var first = Mockito.mock(ApplicationContext.class);
        var second = Mockito.mock(ApplicationContext.class);

        ApplicationContextHolder.setContext(first);
        ApplicationContextHolder.setContext(second);

        assertThat(ApplicationContextHolder.getContext()).isSameAs(first);
    }
}
