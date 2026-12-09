package com.example.config_client;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("dev")
class ConfigClientApplicationTests {

    @Value("${message}")
    private String message;

    @Test
    void shouldLoadDevConfiguration() {
        assertEquals("Hello from DEV configuration!", message);
    }
}