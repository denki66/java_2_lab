package org.example;

import org.example.lexer.Lexer;
import org.example.parser.Parser;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите выражение:");

        String input = scanner.nextLine();

        try {
            Lexer lexer = new Lexer(input);
            Parser parser = new Parser(lexer.tokenize());

            double result = parser.parse();

            System.out.println("Результат: " + result);

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}