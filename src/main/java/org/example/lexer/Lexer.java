package org.example.lexer;

import org.example.model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Лексер — разбивает строку на токены
 */
public class Lexer {

    private final String input;
    private int pos = 0;

    public Lexer(String input) {
        this.input = input.replaceAll("\\s+", "");
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();

        while (pos < input.length()) {
            char current = input.charAt(pos);

            if (Character.isDigit(current)) {
                tokens.add(number());
            } else if (Character.isLetter(current)) {
                tokens.add(identifier());
            } else {
                switch (current) {
                    case '+':
                        tokens.add(new Token(TokenType.PLUS, "+"));
                        break;
                    case '-':
                        tokens.add(new Token(TokenType.MINUS, "-"));
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.MULTIPLY, "*"));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.DIVIDE, "/"));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, "("));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, ")"));
                        break;
                    default:
                        throw new RuntimeException("Неизвестный символ: " + current);
                }
                pos++;
            }
        }

        tokens.add(new Token(TokenType.EOF, ""));
        return tokens;
    }

    private Token number() {
        StringBuilder sb = new StringBuilder();

        while (pos < input.length() &&
                (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
            sb.append(input.charAt(pos++));
        }

        return new Token(TokenType.NUMBER, sb.toString());
    }

    private Token identifier() {
        StringBuilder sb = new StringBuilder();

        while (pos < input.length() && Character.isLetter(input.charAt(pos))) {
            sb.append(input.charAt(pos++));
        }

        String name = sb.toString();

        if (name.equals("sin") || name.equals("cos")) {
            return new Token(TokenType.FUNCTION, name);
        }

        return new Token(TokenType.VARIABLE, name);
    }
}