package org.example.interpreter;

/**
 * Исключение времени выполнения, сигнализирующее об ошибках в работе интерпретатора УВМ.
 *
 * <p>Выбрасывается при попытке декодировать неизвестный опкод, выходе за границы
 * адресного пространства памяти или ошибках формирования дампа.
 */
public class InterpreterException extends RuntimeException {
    /**
     * Создает новое исключение с подробным описанием ошибки.
     *
     * @param message сообщение с описанием причины сбоя
     */
    public InterpreterException(String message) {
        super(message);
    }
}
