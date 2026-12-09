package com.ericikeda.designpatterns.creational.singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class AppConfigTest {

    @Test
    void shouldReturnTheSameInstance() {
        AppConfig first = AppConfig.getInstance();
        AppConfig second = AppConfig.getInstance();

        assertSame(first, second);
    }

    @Test
    void shouldExposeApplicationName() {
        assertEquals("Java Design Patterns", AppConfig.getInstance().getApplicationName());
    }
}
