package ru.jest220.filter;

import java.io.*;
import java.math.BigDecimal;
import java.math.BigInteger;

public class FileProcessor {

    private final WriterManager writerManager;
    private final Statistics<BigInteger> intStats = new IntegerStatistics();
    private final Statistics<BigDecimal> floatStats = new FloatStatistics();
    private final Statistics<String> stringStats = new StringStatistics();

    public FileProcessor(WriterManager writerManager) {
        this.writerManager = writerManager;
    }

    public void processFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                processLine(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + fileName + " -> " + e.getMessage());
        }
    }

    private void processLine(String line) {

        try {
            if (line.matches("^-?\\d+$")) {
                writerManager.write(DataType.INTEGER, line);
                intStats.add(new BigInteger(line));
            } else if (line.matches("^-?\\d*\\.\\d+([eE][-+]?\\d+)?$") ||
                       line.matches("^-?\\d+[eE][-+]?\\d+$")) {
                writerManager.write(DataType.FLOAT, line);
                floatStats.add(new BigDecimal(line));
            } else {
                writerManager.write(DataType.STRING, line);
                stringStats.add(line);
            }
        } catch (Exception e) {
            System.err.println("Error processing line: " + line);
        }
    }

    public void printStatistics(Arguments args) {
        if (args.isShortStats()) {
            intStats.printShort();
            floatStats.printShort();
            stringStats.printShort();
        }

        if (args.isFullStats()) {
            intStats.printFull();
            floatStats.printFull();
            stringStats.printFull();
        }
    }
}
