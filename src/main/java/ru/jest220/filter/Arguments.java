package ru.jest220.filter;

import java.util.ArrayList;
import java.util.List;

public class Arguments {

    private String outputDir = ".";
    private String prefix = "";
    private boolean append = false;
    private boolean shortStats = false;
    private boolean fullStats = false;
    private final List<String> inputFiles = new ArrayList<>();

    public static Arguments parse(String[] args) {
        Arguments arguments = new Arguments();

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-o":
                    if (i + 1 < args.length) {
                        arguments.outputDir = args[++i];
                    } else {
                        throw new IllegalArgumentException("Missing path after -o");
                    }
                    break;
                case "-p":
                    if (i + 1 < args.length) {
                        arguments.prefix = args[++i];
                    } else {
                        throw new IllegalArgumentException("Missing prefix after -p");
                    }
                    break;
                case "-a":
                    arguments.append = true;
                    break;
                case "-s":
                    arguments.shortStats = true;
                    break;
                case "-f":
                    arguments.fullStats = true;
                    break;
                default:
                    arguments.inputFiles.add(args[i]);
            }
        }

        if (arguments.inputFiles.isEmpty()) {
            throw new IllegalArgumentException("No input files provided");
        }

        return arguments;
    }

    public String getOutputDir() { return outputDir; }
    public String getPrefix() { return prefix; }
    public boolean isAppend() { return append; }
    public boolean isShortStats() { return shortStats; }
    public boolean isFullStats() { return fullStats; }
    public List<String> getInputFiles() { return inputFiles; }
}
