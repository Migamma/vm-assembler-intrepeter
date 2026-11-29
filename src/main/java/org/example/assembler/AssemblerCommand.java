package org.example.assembler;

/**
 * Внутреннее представление команды ассемблера
 *
 * @param a код команды
 * @param b смысл зависит от команды
 * @param c смысл зависит от команды
 */
public record AssemblerCommand(int a, int b, int c) {}
