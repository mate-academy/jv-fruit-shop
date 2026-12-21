package core.basesyntax.service.impl;

import core.basesyntax.service.Writing;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterImpl implements Writing {

    @Override
    public void write(String filePath, String data) {
        if (filePath == null || filePath.isBlank()) {
            throw new RuntimeException("Invalid file path");
        }
        if (data == null) {
            throw new RuntimeException("Data can't be null");
        }
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(filePath))) {
            bufferedWriter.write(data);
        } catch (IOException e) {
            throw new RuntimeException("file: " + filePath + " can't be write.", e);
        }
    }
}
