package org.example.assembler;

/**
 * Ошибка ассемблирования: текст программы содержит команду,
 * которую ассемблер не может разобрать.
 */
public class AssemblerException extends RuntimeException {
    /**
     * Создаёт исключение с понятным пользователю описанием ошибки.
     *
     * @param message текст ошибки с номером строки программы
     */
    public AssemblerException(String message) {
        super(message);
    }
}
