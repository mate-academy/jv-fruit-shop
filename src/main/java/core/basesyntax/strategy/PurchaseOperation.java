package core.basesyntax.strategy;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;

public class PurchaseOperation implements OperationHandler {
    private final Storage storage;

    public PurchaseOperation(Storage storage) {
        if (storage == null) {
            throw new IllegalArgumentException("Storage cannot be null");
        }
        this.storage = storage;
    }

    @Override
    public void apply(FruitTransaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction cannot be null");
        }
        int current = storage.getFruits().getOrDefault(transaction.getFruit(), 0);
        int bought = transaction.getQuantity();
        int remaining = current - bought;
        if (remaining < 0) {
            throw new RuntimeException("Cannot be less than 0");
        }
        storage.getFruits().put(transaction.getFruit(), remaining);
    }
}
