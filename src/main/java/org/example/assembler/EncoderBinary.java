package org.example.assembler;

import java.util.ArrayList;
import java.util.List;


/**
 * класс для побайтового разбиения комманд с параметрами
 */
public class EncoderBinary {
    public static final int CMD_LOAD = 44;
    public static final int CMD_READ = 36;
    public static final int CMD_WRITE = 13;
    public static final int CMD_ABS = 63;

    /**
     * вспомогательный метод для разбиения комманд по байтам следуя условию задачи
     * @param command комманда ассемблера
     * @return побайтовое представление комманды
     */
    public byte[] encodeCommand(AssemblerCommand command){
        byte[] commandByte;
        if (command.a() == CMD_LOAD){
            commandByte = new byte[3];
            int packed = command.a() | ((command.b() & 0x1FFF) << 6) | (command.c() << 19);
            commandByte[0] = (byte) (packed & 0xFF);
            commandByte[1] = (byte) ((packed >> 8) & 0xFF);
            commandByte[2] = (byte) ((packed >> 16) & 0xFF);
        } else if (command.a() == CMD_READ || command.a() == CMD_WRITE || command.a() == CMD_ABS) {
            commandByte = new byte[2];
            int packed = command.a() | (command.b() << 6) | (command.c() << 11);
            commandByte[0] = (byte) (packed & 0xFF);
            commandByte[1] = (byte) ((packed >> 8) & 0xFF);
        } else{
            throw new AssemblerException("Ошибка при создании байта команды");
        }


        return commandByte;
    }


    /**
     * метод для представления всех команд и их аргуметов в байтовом представлении
     * @param commands комманды из файла
     * @return побайтовое представление всех команд
     */
    public byte[] encode(List<AssemblerCommand> commands){
        List<Byte> byteList = new ArrayList<>();
        for (AssemblerCommand cmd : commands){
            byte[] cmdByte = encodeCommand(cmd);
            for (byte commandByte : cmdByte){
                byteList.add(commandByte);
            }
        }

        byte[] resultByte = new byte[byteList.size()];
        for (int i = 0; i < byteList.size(); i++){
            resultByte[i] = byteList.get(i);
        }
        return resultByte;
    }
}
