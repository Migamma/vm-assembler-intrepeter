package org.example;

import org.example.assembler.Assembler;
import org.example.assembler.AssemblerCommand;
import org.example.assembler.AssemblerException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Точка входа ассемблера учебной виртуальной машины (УВМ).
 *
 * <p>Читает программу на языке ассемблера, переводит её во внутреннее
 * представление и в режиме тестирования выводит поля A, B и C каждой команды.
 */
public class Main {
    private static final int MIN_ARGS = 2;
    private static final int TEST_MODE_ARGS = 3;
    /**
     * Запускает ассемблер.
     *
     * @param args путь к исходному файлу программы ({@code .uvm}),
     *             путь к выходному двоичному файлу и необязательный
     *             флаг {@code --test}, включающий режим тестирования
     */
    public static void main(String[] args) {
        if (args.length < MIN_ARGS) {
            System.out.println("Usage: java -jar app.jar <source.uvm> <output.bin> [--test]");
            System.exit(1);
        }
        boolean flag = false;
        if (args.length == TEST_MODE_ARGS && args[2].equals("--test")) {
            flag = true;
        }
        try {
            List<String> lines = Files.readAllLines(Path.of(args[0]));
            Assembler assembler = new Assembler(lines);
            List<AssemblerCommand> commands = new ArrayList<>();
            commands = assembler.parse();
            if (flag) {
                printTest(commands);
            }
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл: " + e.getMessage());
        } catch (AssemblerException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Выводит внутреннее представление программы: поля A, B и C
     * каждой команды в формате, как в тестах спецификации УВМ.
     *
     * @param commands команды программы
     */
    public static void printTest(List<AssemblerCommand> commands) {
        for (AssemblerCommand com : commands) {
            System.out.println("A=" + com.a() + " " + "B=" + com.b() + " " + "C=" + com.c());
        }
    }
}
