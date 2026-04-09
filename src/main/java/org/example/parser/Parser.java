package org.example.parser;

import org.example.model.Token;
import org.example.model.TokenType;

import java.util.List;

public class Parser {

    private final List<Token> tokens;
    private int pos = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public double parse() {
        double result = expression();

        if (current().getType() != TokenType.EOF) {
            throw new RuntimeException("Лишние символы в выражении");
        }

        return result;
    }


    private double expression() {
        double result = term();

        while (current().getType() == TokenType.PLUS ||
                current().getType() == TokenType.MINUS) {

            if (match(TokenType.PLUS)) {
                result += term();
            } else {
                match(TokenType.MINUS);
                result -= term();
            }
        }

        return result;
    }

    private double term() {
        double result = factor();

        while (current().getType() == TokenType.MULTIPLY ||
                current().getType() == TokenType.DIVIDE) {

            if (match(TokenType.MULTIPLY)) {
                result *= factor();
            } else {
                match(TokenType.DIVIDE);
                double divisor = factor();

                if (divisor == 0) {
                    throw new RuntimeException("Деление на ноль");
                }

                result /= divisor;
            }
        }

        return result;
    }

    private double factor() {
        Token token = current();

        if (match(TokenType.NUMBER)) {
            return Double.parseDouble(token.getValue());
        }

        if (match(TokenType.FUNCTION)) {
            String func = token.getValue();

            match(TokenType.LPAREN);
            double value = expression();
            match(TokenType.RPAREN);

            return applyFunction(func, value);
        }

        if (match(TokenType.LPAREN)) {
            double result = expression();
            match(TokenType.RPAREN);
            return result;
        }

        throw new RuntimeException("Ошибка в выражении: " + token.getValue());
    }


    private double applyFunction(String func, double value) {
        switch (func) {
            case "sin":
                return Math.sin(value);
            case "cos":
                return Math.cos(value);
            default:
                throw new RuntimeException("Неизвестная функция: " + func);
        }
    }


    private boolean match(TokenType type) {
        if (current().getType() == type) {
            pos++;
            return true;
        }
        return false;
    }

    private Token current() {
        return tokens.get(pos);
    }
}