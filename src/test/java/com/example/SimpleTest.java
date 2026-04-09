package com.example;

import org.example.model.Token;
import org.example.model.TokenType;
import  org.example.lexer.Lexer;

import org.junit.jupiter.api.Test;
import java.util.List;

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

    @Test
    void testSimpleExpression() {
        Lexer lexer = new Lexer("2+3");

        List<Token> tokens = lexer.tokenize();

        assertEquals(4, tokens.size()); // 2, +, 3, EOF
    }

    @Test
    void testWithFunction() {
        Lexer lexer = new Lexer("sin(x)");

        List<Token> tokens = lexer.tokenize();

        assertEquals("sin", tokens.get(0).getValue());
    }

    @Test
    void testInvalidCharacter() {
        Lexer lexer = new Lexer("2+@");

        assertThrows(RuntimeException.class, lexer::tokenize);
    }

}