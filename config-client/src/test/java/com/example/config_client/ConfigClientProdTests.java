package com.example.config_client;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("prod")
class ConfigClientProdTests {

    @Value("${message}")
    private String message;

    @Test
    void shouldLoadProdConfiguration() {
        assertEquals("Hello from PROD configuration!", message);
    }
}