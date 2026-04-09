package com.example;

import org.example.model.Token;
import org.example.model.TokenType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SampleTest {

    @Test
    void testSimple() {
        assertEquals(4, 2 + 2);
    }

    @Test
    void testTokenCreation() {
        Token token = new Token(TokenType.NUMBER, "123");

        assertEquals(TokenType.NUMBER, token.getType());
        assertEquals("123", token.getValue());
    }
}