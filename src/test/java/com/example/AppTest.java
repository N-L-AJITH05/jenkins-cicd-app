package com.example;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void mainRunsWithoutError() {
        assertDoesNotThrow(() -> App.main(new String[] {}));
    }
}
