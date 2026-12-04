package org.example.interpreter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Исполнитель командной строки для виртуальной машины УВМ.
 *
 * <p>Отвечает за считывание скомпилированного бинарного файла, его передачу
 * в {@link Interpreter} для исполнения и последующую запись среза памяти в файл дампа.
 */
public class InterpreterRun {
    /**
     * Запускает виртуальную машину с заданными параметрами.
     *
     * @param args массив аргументов командной строки:
     *             {@code args[0]} — путь к входному бинарному файлу ({@code .bin}),
     *             {@code args[1]} — путь к выходному файлу дампа ({@code .csv}),
     *             {@code args[2]} — начальный адрес памяти для дампа,
     *             {@code args[3]} — конечный адрес памяти для дампа.
     */
    public static void run(String[] args) {
        try {
            byte[] bytecode = Files.readAllBytes(Path.of(args[0]));
            int from = Integer.parseInt(args[2]);
            int to = Integer.parseInt(args[3]);
            Interpreter interpreter = new Interpreter();
            interpreter.execute(bytecode);
            interpreter.dumpMemory(Path.of(args[1]), from, to);
            System.out.println("Выполнения завершено успешно. Дамп памяти записан: " + args[1]);
        } catch (IOException e) {
            System.err.println("Ошибка чтения бинарного файла: " + e.getMessage());
            System.exit(1);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка чтения бинарного файла: " + e.getMessage());
            System.exit(1);
        } catch (InterpreterException e) {
            System.err.println("Ошибка интерпретатора: " + e.getMessage());
            System.exit(1);
        }
    }
}
