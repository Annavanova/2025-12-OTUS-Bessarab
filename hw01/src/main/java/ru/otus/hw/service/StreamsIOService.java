package ru.otus.hw.service;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

public class StreamsIOService implements IOService{
    private final PrintStream out;
    private final Scanner scanner;

    public StreamsIOService(InputStream in, PrintStream out) {
        this.out = out;
        this.scanner = new Scanner(in);
    }

    @Override
    public void printLine(String s) {
        out.println(s);
    }

    @Override
    public void printFormattedLine(String s, Object... args) {
        out.printf(s + "%n", args);
    }

    @Override
    public String readString() {
        return scanner.nextLine();
    }

    @Override
    public String readStringWithPrompt(String prompt) {
        printLine(prompt);
        return scanner.nextLine();
    }

    @Override
    public int readIntForRange(int min, int max, String errorMessage) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value < min || value > max) {
                    printLine(errorMessage);
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                printLine(errorMessage);
            }
        }
    }
}
