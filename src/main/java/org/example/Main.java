package org.example;

import org.example.assembler.*;
import org.example.interpreter.InterpreterRun;


/**
 * Главная точка входа (диспетчер) для учебной виртуальной машины (УВМ).
 *
 * <p>Маршрутизирует вызовы на основе количества переданных аргументов командной строки:
 * <ul>
 *   <li>2 или 3 аргумента — запуск ассемблера (трансляция исходного кода {@code .uvm} в бинарный файл).</li>
 *   <li>4 аргумента — запуск интерпретатора (исполнение байт-кода и выгрузка дампа памяти в CSV).</li>
 * </ul>
 */
public class Main {
    private static final int ASSEMBLER_MIN_ARGS = 2;
    private static final int ASSEMBLER_MAX_ARGS = 3;
    private static final int INTERPRETER_ARGS = 4;
    /**
     * Главная точка входа (диспетчер) для учебной виртуальной машины (УВМ).
     *
     * <p>Маршрутизирует вызовы на основе количества переданных аргументов командной строки:
     * <ul>
     *   <li>2 или 3 аргумента — запуск ассемблера (трансляция исходного кода {@code .uvm} в бинарный файл).</li>
     *   <li>4 аргумента — запуск интерпретатора (исполнение байт-кода и выгрузка дампа памяти в CSV).</li>
     * </ul>
     */
    public static void main(String[] args) {
        if (args.length == ASSEMBLER_MIN_ARGS || args.length == ASSEMBLER_MAX_ARGS){
            AssemblerRun.run(args);
        } else if (args.length == INTERPRETER_ARGS){
            InterpreterRun.run(args);
        } else {
            System.out.println("Если нужно использовать ассемблер, то нужно ввести: <source.uvm> " +
                    "<output.bin> [--test]" );
            System.out.println("Если нужно использовать интерпретатор, то нужно использовать: " +
                    "<program.bin> <result.csv> <from> <to>");
            System.exit(1);
        }
    }
}
