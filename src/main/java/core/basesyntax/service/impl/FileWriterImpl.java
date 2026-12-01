package core.basesyntax.service.impl;

import core.basesyntax.service.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileWriterImpl implements FileWriter {
    @Override
    public void write(String resultRep, String csvFile) {
        if (resultRep == null || csvFile == null) {
            throw new IllegalArgumentException("Report content or file path cannot be null");
        }
        try {
            Files.writeString(Path.of(csvFile), resultRep);
        } catch (IOException e) {
            throw new RuntimeException("Can't write the file" + csvFile, e);
        }
    }
}
