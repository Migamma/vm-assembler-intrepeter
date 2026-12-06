package org.example.interpreter;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Интерпретатор учебной виртуальной машины (УВМ).
 *
 * <p>Моделирует процессор с 32 регистрами общего назначения, памятью на 1024 ячейки
 * и счётчиком команд (PC). Поддерживает команды загрузки константы, чтения/записи
 * оперативной памяти и вычисления модуля числа.
 */
public class Interpreter {
    private static final int OPCODE_LOAD = 44;
    private static final int  OPCODE_READ = 36;
    private static final int OPCODE_WRITE = 13;
    private static final int OPCODE_ABS = 63;
    private final int[] registers = new int[32];
    private final int[] memory = new int[1024];
    private int pc = 0;


    /**
     * Выполняет двухоперандные инструкции виртуальной машины (read, write, abs).
     *
     * @param opcode код операции
     * @param b      первый операнд (индекс регистра источника/адреса)
     * @param c      второй операнд (индекс регистра назначения/значения)
     */
    private void command(int opcode, int b, int c) {
        switch (opcode) {
            case OPCODE_READ:
                int address = registers[b];
                checkMemory(address);
                registers[c] = memory[address];
                break;

            case OPCODE_WRITE:
                int add = registers[b];
                checkMemory(add);
                memory[add] = registers[c];
                break;

            case OPCODE_ABS:
                registers[c] = Math.abs(registers[b]);
                break;

            default:
                throw new InterpreterException("Неизвестная комманда: " + opcode);
        }
    }

    /**
     * Проверяет корректность адреса памяти.
     *
     * @param address проверяемый физический адрес
     * @throws InterpreterException если адрес выходит за пределы массива памяти
     */
    private void checkMemory(int address) {
        if (address < 0 || address >= memory.length) {
            throw new InterpreterException("Выход за пределы памяти");
        }
    }

    /**
     * Выполняет последовательность байт-кода УВМ.
     *
     * @param bytecode массив байтов скомпилированной программы
     * @throws InterpreterException если встречена неизвестная инструкция
     *                              или нарушены границы памяти при исполнении
     */
    public void execute(byte[] bytecode) {
        pc = 0;
        while (pc < bytecode.length) {
            int b0 = bytecode[pc] & 0xFF;
            int opcode = b0 & 0x3F;
            if (opcode == OPCODE_LOAD) {
                int b1 = bytecode[pc + 1] & 0xFF;
                int b2 = bytecode[pc + 2] & 0xFF;
                int packed = b0 | (b1 << 8) | (b2 << 16);
                int b = (packed >> 6) & 0x1FFF;
                if ((b & 0x1000) != 0){
                    b |= ~0x1FFF;
                }
                int c = (packed >> 19) & 0x1F;
                registers[c] = b;
                pc += 3;
            } else if (opcode == OPCODE_READ || opcode == OPCODE_WRITE || opcode == OPCODE_ABS) {
                int b1 = bytecode[pc + 1] & 0xFF;
                int packed = b0 | (b1 << 8);
                int b = (packed >> 6) & 0x1F;
                int c = (packed >> 11) & 0x1F;
                command(opcode, b, c);
                pc += 2;
            } else {
                throw new InterpreterException("Не вышло прочитать бинраный код");
            }
        }
    }

    /**
     * Выгружает диапазон ячеек оперативной памяти в файл формата CSV.
     *
     * @param path путь к создаваемому CSV-файлу
     * @param from начальный адрес диапазона памяти (включительно)
     * @param to   конечный адрес диапазона памяти (включительно)
     * @throws InterpreterException если границы диапазона некорректны
     *                              или произошла ошибка записи в файл
     */
    public void dumpMemory(Path path, int from, int to) {
        if (from >= 0 && to < memory.length && from <= to) {
            try (BufferedWriter writer = Files.newBufferedWriter(path)) {
                writer.write("address,value");
                writer.newLine();
                for (int i = from; i <= to; i++) {
                    writer.write(i + "," + memory[i]);
                    writer.newLine();
                }
            } catch (IOException e) {
                throw new InterpreterException("Ошибка записи дампа памяти в файл: " + e.getMessage());
            }
        } else {
            throw new InterpreterException("Не удается сделать дамп памяти");
        }
    }
}
