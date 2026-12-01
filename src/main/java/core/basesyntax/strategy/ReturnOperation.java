package core.basesyntax.strategy;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;

public class ReturnOperation implements OperationHandler {
    private final Storage storage;

    public ReturnOperation(Storage storage) {
        this.storage = storage;
    }

    @Override
    public void apply(FruitTransaction transaction) {
        int current = storage.getFruits().getOrDefault(transaction.getFruit(), 0);
        int toReturn = transaction.getQuantity();
        int returned = current + toReturn;
        storage.getFruits().put(transaction.getFruit(), returned);
    }
}
