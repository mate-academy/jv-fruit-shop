package core.basesyntax.service.impl;

import core.basesyntax.model.FruitTransaction;
import core.basesyntax.service.DataConverter;
import java.util.List;
import java.util.stream.Collectors;

public class DataConverterImpl implements DataConverter {
    @Override
    public List<FruitTransaction> convertToTransaction(List<String> input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        List<FruitTransaction> transactions = input.stream()
                .skip(1)
                .map(s -> {
                    if (s == null) {
                        throw new IllegalArgumentException("CSV line cannot be null");
                    }
                    return s.split(",", -1);
                })
                .map(n -> {
                            if (n.length != 3) {
                                throw new IllegalArgumentException("Invalid CSV line");
                            }
                            int quantity = Integer.parseInt(n[2]);
                            if (quantity < 0) {
                                throw new IllegalArgumentException("Quantity cannot be negative");
                            }
                            if (n[1].isBlank()) {
                                throw new IllegalArgumentException("Fruit name cannot be blank");
                            }
                            return new FruitTransaction(FruitTransaction.Operation.fromCode(
                                    n[0]), n[1], quantity);
                            }
                )
                .collect(Collectors.toList());
        return transactions;
    }
}
