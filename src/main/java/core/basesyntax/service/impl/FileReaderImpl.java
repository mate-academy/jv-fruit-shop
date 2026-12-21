package core.basesyntax.service.impl;

import core.basesyntax.service.Reading;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;
import java.util.stream.Collectors;

public class FileReaderImpl implements Reading {
    @Override
    public List<String> read(String filePath) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath))) {
            return bufferedReader.lines().collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("File - " + filePath + " can't be rading.", e);
        }
    }
}
