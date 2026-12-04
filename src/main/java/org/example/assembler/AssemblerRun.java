package org.example.assembler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Исполнитель командной строки для подсистемы ассемблера УВМ.
 *
 * <p>Отвечает за чтение исходного кода программы, трансляцию в бинарный формат,
 * сохранение на диск и опциональный вывод отладочной информации по командам.
 */
public class AssemblerRun {
    private static final int TEST_MODE_ARGS_COUNT = 3;

    /**
     * Запускает процесс ассемблирования по переданным параметрам.
     *
     * @param args аргументы командной строки:
     *             {@code args[0]} — путь к файлу с исходным кодом ({@code .uvm}),
     *             {@code args[1]} — путь к результирующему бинарному файлу ({@code .bin}),
     *             {@code args[2]} (опционально) — флаг {@code --test} для вывода байт-кода команд.
     */
    public static void run(String[] args) {
        boolean flag = false;
        if (args.length == TEST_MODE_ARGS_COUNT && args[2].equals("--test")) {
            flag = true;
        }
        try {
            List<String> lines = Files.readAllLines(Path.of(args[0]));
            Assembler assembler = new Assembler(lines);
            List<AssemblerCommand> commands = assembler.parse();
            ;
            EncoderBinary encoder = new EncoderBinary();
            byte[] commandsByte = encoder.encode(commands);

            saveBinary(Path.of(args[1]), commandsByte);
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
    private static void printTest(List<AssemblerCommand> commands) {
        EncoderBinary encoder = new EncoderBinary();
        for (AssemblerCommand com : commands) {
            byte[] cmdBytes = encoder.encodeCommand(com);
            List<String> hexList = new ArrayList<>();
            for (byte b : cmdBytes) {
                hexList.add(String.format("0x%02X", b));
            }
            System.out.println(String.join(", ", hexList));
        }
    }

    /**
     * метод для создания бинарного файла по полученным данным
     *
     * @param outputPath путь к бинарному файлу
     * @param data       данные для бинарного файла
     */
    private static void saveBinary(Path outputPath, byte[] data) {
        try {
            Files.write(outputPath, data);
            System.out.println("Размер бинарного файла: " + data.length + " Байт");
        } catch (IOException e) {
            System.err.println("Не удалось записаь файл: " + e.getMessage());
        }
    }
}
