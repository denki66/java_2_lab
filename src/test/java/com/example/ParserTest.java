package com.example;

import org.example.lexer.Lexer;
import org.example.parser.Parser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class ParserTest {
    @Test
    void testSimple() {
        Parser parser = new Parser(new Lexer("2+3").tokenize());
        assertEquals(5, parser.parse());
    }

    @Test
    void testPriority() {
        Parser parser = new Parser(new Lexer("2+3*4").tokenize());
        assertEquals(14, parser.parse());
    }

    @Test
    void testBrackets() {
        Parser parser = new Parser(new Lexer("(2+3)*4").tokenize());
        assertEquals(20, parser.parse());
    }

    @Test
    void testDivisionByZero() {
        Parser parser = new Parser(new Lexer("2/0").tokenize());
        assertThrows(RuntimeException.class, parser::parse);
    }
}
