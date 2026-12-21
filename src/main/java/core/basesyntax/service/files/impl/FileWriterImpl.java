package core.basesyntax.service.files.impl;

import core.basesyntax.service.files.Writing;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterImpl implements Writing {

    @Override
    public void write(String filePath, String data) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(filePath))) {
            bufferedWriter.write(data);
        } catch (IOException e) {
            throw new RuntimeException("file: " + filePath + " can't be write.", e);
        }
    }
}
