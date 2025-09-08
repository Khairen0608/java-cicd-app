package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {
    @Test
    public void testMessage() {
        String message = "Hello CI/CD Pipeline with Java!";
        assertEquals("Hello CI/CD Pipeline with Java!", message);
    }
}
