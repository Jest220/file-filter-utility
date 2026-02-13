package ru.jest220.filter;

public class Main {

    public static void main(String[] args) {

        try {
            Arguments arguments = Arguments.parse(args);
            WriterManager writerManager = new WriterManager(arguments);
            FileProcessor processor = new FileProcessor(writerManager);

            for (String file : arguments.getInputFiles()) {
                processor.processFile(file);
            }

            processor.printStatistics(arguments);
            writerManager.closeAll();

        } catch (Exception e) {
            System.err.println("Fatal error: " + e.getMessage());
        }
    }
}
