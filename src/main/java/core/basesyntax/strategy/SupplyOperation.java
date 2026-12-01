package core.basesyntax.strategy;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;

public class SupplyOperation implements OperationHandler {
    private final Storage storage;

    public SupplyOperation(Storage storage) {
        this.storage = storage;
    }

    @Override
    public void apply(FruitTransaction transaction) {
        int current = storage.getFruits().getOrDefault(transaction.getFruit(), 0);
        int add = transaction.getQuantity();
        int newCurrent = current + add;
        storage.getFruits().put(transaction.getFruit(), newCurrent);
    }

}
