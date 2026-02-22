package ru.jest220.filter;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {

        try {
            Arguments arguments = Arguments.parse(args);
            WriterManager writerManager = new WriterManager(arguments);
            FileProcessor processor = new FileProcessor(writerManager);

            int poolSize = Math.max(1, Math.min(
                    arguments.getInputFiles().size(),
                    Runtime.getRuntime().availableProcessors()));
            ExecutorService executor = Executors.newFixedThreadPool(poolSize);

            for (String file : arguments.getInputFiles()) {
                executor.submit(() -> processor.processFile(file));
            }

            executor.shutdown();
            try {
                if (!executor.awaitTermination(Integer.MAX_VALUE, TimeUnit.MILLISECONDS)) {
                    System.err.println("Timeout while waiting for file processing to complete.");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("File processing interrupted: " + e.getMessage());
            }

            processor.printStatistics(arguments);
            writerManager.closeAll();

        } catch (Exception e) {
            System.err.println("Fatal error: " + e.getMessage());
        }
    }
}
