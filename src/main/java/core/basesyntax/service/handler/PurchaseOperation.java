package core.basesyntax.service.handler;

import core.basesyntax.model.FruitTransactional;
import core.basesyntax.storage.Storage;

public class PurchaseOperation implements OperationHandler {

    @Override
    public void handle(FruitTransactional transactional) {
        int currentQuantity = Storage.FRUITS.getOrDefault(transactional.getFruit(), 0)
                - transactional.getQuantity();
        Storage.FRUITS.put(transactional.getFruit(), currentQuantity);
    }
}
