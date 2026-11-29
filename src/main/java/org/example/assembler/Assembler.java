package org.example.assembler;


import java.util.ArrayList;
import java.util.List;

/**
 * Ассемблер УВМ: переводит текст программы во внутреннее представление,
 * то есть в список команд с полями A, B и C.
 */
public class Assembler {
    /**
     * Строки исходного текста программы.
     */
    private List<String> lines;

    /**
     * Определяет код команды (поле A) по её мнемонике.
     *
     * @param command     мнемоника команды: load, read, write или abs
     * @param numberLines индекс строки в программе (с нуля) для сообщения об ошибке
     * @return код команды
     * @throws AssemblerException если мнемоника неизвестна
     */
    private int chooseCommand(String command, int numberLines) {
        if (command.equals("load")) {
            return 44;
        } else if (command.equals("read")) {
            return 36;
        } else if (command.equals("write")) {
            return 13;
        } else if (command.equals("abs")) {
            return 63;
        } else {
            throw new AssemblerException("Ошибка ввода команды в строке " + (numberLines + 1));
        }
    }

    /**
     * Создаёт ассемблер для заданной программы.
     *
     * @param lines строки исходного текста программы
     */
    public Assembler(List<String> lines) {
        this.lines = lines;
    }

    /**
     * Переводит программу во внутреннее представление.
     *
     * <p>Каждая строка вида {@code мнемоника B C} превращается в команду
     * с полями A, B и C. Строки из одного слова, в том числе пустые, пропускаются.
     *
     * @return список команд в порядке их следования в программе
     * @throws AssemblerException если в строке неизвестная команда
     */
    public List<AssemblerCommand> parse() {
        List<AssemblerCommand> result = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            String[] command = lines.get(i).trim().split("\\s+");
            if (command.length == 1) {
                continue;
            }
            int commandAssembler = chooseCommand(command[0], i);
            AssemblerCommand instruction = new AssemblerCommand(commandAssembler,
                    Integer.parseInt(command[1]),
                    Integer.parseInt(command[2]));
            result.add(instruction);
        }
        return result;
    }


}
