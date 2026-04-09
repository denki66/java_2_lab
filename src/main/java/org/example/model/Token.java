package org.example.model;
/**
 * Токен - это минимальная единица математического выражения.
 * Например: число, оператор или функция
 *  */

public class Token {
    /** Тип токена */
    private final TokenType type;
    /** Значение токена (123, "sin", "+" и тд) */
    private final String value;

    /**
     * Создаем новый токен.
     *
     * @param type тип токена
     * @param value строковое значение токена
     * */

    public Token(TokenType type, String value)
    {
        this.type = type;
        this.value = value;
    }

    /**
     * @return тип токена
     * */
    public TokenType getType()
    {
        return type;
    }

    /**
     * @return значение токена
     * */
    public String getValue()
    {
        return value;
    }

}

