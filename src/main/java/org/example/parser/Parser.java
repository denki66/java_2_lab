package org.example.parser;

import org.example.model.Token;
import org.example.model.TokenType;

import java.util.List;


/**
 * Синтаксический анализатор и вычислитель выражения.
 *
 * Поддерживает:
 * - операторы "+", "-", "*" , "/"
 * - скобки
 * - функции sin(), cos()
 *
 * Использует рекурсивный спуск.
 * */
public class Parser {

    private final List<Token> tokens;
    private int pos = 0;

    /**
     * @param tokens список токенов от Lexer
     * */
    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    /**
     * Запускает вычисление выражения.
     *
     * @return результат вычисления
     * @throws RuntimeException если выражение содержит ошибки или лишние символы
     * */
    public double parse() {
        double result = expression();

        if (current().getType() != TokenType.EOF) {
            throw new RuntimeException("Лишние символы в выражении");
        }

        return result;
    }

    /**
     * Обрабатывает выражения уровня + и -.
     * */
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

    /**
     * Обрабатывает выражения уровня * и /.
     * */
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

    /**
     * Обрабатывает базовые элементы выражения:
     * число, функцию или выражение в скобках.
     * */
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

    /**
     * Применяет математическую функцию к аргументу.
     *
     * @param func имя функции (sin, cos)
     * @param value аргумент функции
     * @return результат вычисления функции
     * @throws RuntimeException если функция неизвестна
     * */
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

    /**
     * Проверяет текущий токен и при совпадении с ожидаемым
     * сдвигает позицию вперёд.
     *
     * @param type ожидаемый тип токена
     * @return true если токен совпал, иначе false
     * */
    private boolean match(TokenType type) {
        if (current().getType() == type) {
            pos++;
            return true;
        }
        return false;
    }

    /**
     * Возвращает текущий токен без сдвига позиции.
     *
     * @return текущий токен
     * */
    private Token current() {
        return tokens.get(pos);
    }
}