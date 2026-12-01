package core.basesyntax.service.impl;

import core.basesyntax.db.Storage;
import core.basesyntax.service.ReportGenerator;
import java.util.stream.Collectors;

public class ReportGeneratorImpl implements ReportGenerator {
    private final Storage storage;

    public ReportGeneratorImpl(Storage storage) {
        if (storage == null) {
            throw new IllegalArgumentException("Storage cannot be null");
        }
        this.storage = storage;
    }

    @Override
    public String getReport() {
        return "fruit,quantity\n" + storage.getFruits().entrySet().stream()
                .map(f -> f.getKey() + "," + f.getValue())
                .collect(Collectors.joining("\n"));
    }
}
