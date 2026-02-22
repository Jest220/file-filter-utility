package ru.jest220.filter;

import java.io.*;
import java.nio.file.*;

public class WriterManager {

    private final Arguments args;

    private BufferedWriter intWriter;
    private BufferedWriter floatWriter;
    private BufferedWriter stringWriter;

    public WriterManager(Arguments args) {
        this.args = args;
    }

    private BufferedWriter createWriter(String name) throws IOException {
        Path path = Paths.get(args.getOutputDir(), args.getPrefix() + name);
        Files.createDirectories(path.getParent());
        return new BufferedWriter(new FileWriter(path.toFile(), args.isAppend()));
    }

    public synchronized void write(DataType type, String value) throws IOException {
        switch (type) {
            case INTEGER:
                if (intWriter == null)
                    intWriter = createWriter("integers.txt");
                intWriter.write(value);
                intWriter.newLine();
                break;
            case FLOAT:
                if (floatWriter == null)
                    floatWriter = createWriter("floats.txt");
                floatWriter.write(value);
                floatWriter.newLine();
                break;
            case STRING:
                if (stringWriter == null)
                    stringWriter = createWriter("strings.txt");
                stringWriter.write(value);
                stringWriter.newLine();
                break;
        }
    }

    public void closeAll() {
        try { if (intWriter != null) intWriter.close(); } catch (IOException ignored) {}
        try { if (floatWriter != null) floatWriter.close(); } catch (IOException ignored) {}
        try { if (stringWriter != null) stringWriter.close(); } catch (IOException ignored) {}
    }
}
