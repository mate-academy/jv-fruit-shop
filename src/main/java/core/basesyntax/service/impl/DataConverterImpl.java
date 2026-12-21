package core.basesyntax.service.impl;

import core.basesyntax.model.FruitTransactional;
import core.basesyntax.model.FruitTransactional.Operation;
import core.basesyntax.service.DataConverter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DataConverterImpl implements DataConverter {

    @Override
    public List<FruitTransactional> convertToTransaction(List<String> data) {
        if (data == null) {
            throw new RuntimeException("Data can't be null");
        }
        return data.stream()
                .skip(1)
                .map(d -> d.split(","))
                .map(this::createTransactional)
                .collect(Collectors.toList());
    }

    @Override
    public String convertToString(Map<String, Integer> data) {
        if (data == null) {
            throw new RuntimeException("Fruits map can't be null");
        }
        return data.entrySet().stream()
                .map(e -> e.getKey() + "," + e.getValue())
                .collect(Collectors.joining(System.lineSeparator(),
                        "fruit,quantity" + System.lineSeparator(), ""));
    }

    private Operation getOperation(String code) {
        return Arrays.stream(Operation.values())
                .filter(o -> o.getCode().equals(code))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("code - " + code + " is not found."));
    }

    private FruitTransactional createTransactional(String[] data) {
        if (data.length != 3) {
            throw new RuntimeException("data: " + data + " most have not less three value.");
        }
        int quantity = Integer.parseInt(data[2].trim());
        if (quantity < 0) {
            throw new RuntimeException("quantity can't be negative: " + quantity);
        }
        return new FruitTransactional(getOperation(data[0]), data[1], quantity);
    }
}
