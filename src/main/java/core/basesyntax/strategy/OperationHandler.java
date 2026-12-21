package core.basesyntax.strategy;

import core.basesyntax.model.FruitTransactional;

public interface OperationHandler {
    void handle(FruitTransactional transactional);

    default void validate(FruitTransactional transactional) {
        if (transactional == null) {
            throw new RuntimeException("Transaction can't be null.");
        }
        if (transactional.getQuantity() < 0) {
            throw new RuntimeException("balance can't be negative: " + transactional.getQuantity());
        }
        if (transactional.getFruit() == null || transactional.getFruit().isEmpty()) {
            throw new RuntimeException("Invalid fruit name.");
        }
    }
}
